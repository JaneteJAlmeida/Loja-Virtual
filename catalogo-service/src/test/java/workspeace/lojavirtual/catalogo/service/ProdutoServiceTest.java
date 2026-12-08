package workspeace.lojavirtual.catalogo.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import workspeace.lojavirtual.catalogo.domain.Produto;
import workspeace.lojavirtual.catalogo.domain.Promocao;
import workspeace.lojavirtual.catalogo.dto.ProdutoRequest;
import workspeace.lojavirtual.catalogo.exception.ResourceNotFoundException;
import workspeace.lojavirtual.catalogo.repository.ProdutoRepository;
import workspeace.lojavirtual.catalogo.repository.PromocaoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {

    @Mock
    ProdutoRepository produtos;

    @Mock
    PromocaoRepository promocoes;

    @InjectMocks
    ProdutoService service;

    @Test
    void criaProdutosSemPromocao() {
        when(produtos.save(any(Produto.class))).thenAnswer(i -> {
            Produto p = i.getArgument(0);
            p.setId(1L);
            return p;
        });

        var resp = service.criar(new ProdutoRequest(" Camiseta ",
                new BigDecimal("20.00"), null));

        assertEquals("Camiseta", resp.nome());
        assertNull(resp.promocao());
    }

    @Test
    void criaProdutoComPromocaoExistente() {
        Promocao promo = new Promocao("TRES_POR_10", "3 POR 10,00", 3, 3,
                new BigDecimal("10.00"));
        when(promocoes.findById("TRES_POR_10"))
                .thenReturn(Optional.of(promo));
        when(produtos.save(any(Produto.class))).thenAnswer(i -> i.getArgument(0));

        var resp = service.criar(new ProdutoRequest("A",
                new BigDecimal("10.00"), "TRES_POR_10"));

        assertEquals("TRES_POR_10", resp.promocao().codigo());
    }

    @Test
    void promocaoInexistenteGeraNaoEncontrado() {
        when(promocoes.findById("X")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.criar(new ProdutoRequest("A", BigDecimal.ONE, "X")));
        verify(produtos, never()).save(any());
    }

    @Test
    void buscarProdutoInexistenteGeraNaoEncontrado() {
        when(produtos.findById(9L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.buscar(9L));
    }

    @Test
    void removerProdutoInexistenteGeraNaoEncontrado() {
        when(produtos.findById(9L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.remover(9L));
        verify(produtos, never()).delete(any());
    }

    @Test
    void listaEAtualizaProduto() {
        Produto p = new Produto();
        p.setNome("Antigo");
        p.setPreco(BigDecimal.ONE);
        when(produtos.findAll()).thenReturn(List.of(p));
        assertEquals(1, service.listar().size());

        when(produtos.findById(1L)).thenReturn(Optional.of(p));
        var resp = service.atualizar(1L, new ProdutoRequest("Novo",
                BigDecimal.TEN, null));
        assertEquals("Novo", resp.nome());

        service.remover(1L);
        verify(produtos).delete(p);
    }

    @Test
    void criaProdutoComPromocaoEmBrancoIgnoraPromocao() {
        when(produtos.save(any(Produto.class))).thenAnswer(i -> {
            Produto p = i.getArgument(0);
            p.setId(2L);
            return p;
        });

        var resp = service.criar(new ProdutoRequest("Calça", new BigDecimal("80.00"), "   "));

        assertEquals("Calça", resp.nome());
        assertNull(resp.promocao());
        verify(promocoes, never()).findById(any());
    }

    @Test
    void atualizarProdutoInexistenteGeraNaoEncontrado() {
        when(produtos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.atualizar(99L, new ProdutoRequest("Novo", BigDecimal.TEN, null)));
    }
    @Test
    void buscarDeveRetornarProdutoQuandoExistir() {
        Produto p = new Produto();
        p.setId(1L);
        p.setNome("Tênis");
        p.setPreco(new BigDecimal("199.90"));
        when(produtos.findById(1L)).thenReturn(Optional.of(p));

        var resp = service.buscar(1L);

        assertEquals(1L, resp.id());
        assertEquals("Tênis", resp.nome());
        assertEquals(new BigDecimal("199.90"), resp.preco());
    }

}
