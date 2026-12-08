package workspeace.lojavirtual.carrinho.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import workspeace.lojavirtual.carrinho.calculo.CalculadoraPromocao;
import workspeace.lojavirtual.carrinho.calculo.ItemCalculado;
import workspeace.lojavirtual.carrinho.client.CatalogoClient;
import workspeace.lojavirtual.carrinho.client.ProdutoCatalogo;
import workspeace.lojavirtual.carrinho.domain.Carrinho;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoRequest;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;
import workspeace.lojavirtual.carrinho.repository.CarrinhoRepository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarrinhoServiceTest {

    @Mock
    private CarrinhoRepository carrinhos;

    @Mock
    private CatalogoClient catalogo;

    @Mock
    private CalculadoraPromocao calculadora;

    @InjectMocks
    private CarrinhoService service;

    @Test
    void criarDeveSalvarERetornarCarrinhoVazio() {
        when(carrinhos.save(any(Carrinho.class))).thenAnswer(i -> {
            Carrinho c = i.getArgument(0);
            ReflectionTestUtils.setField(c, "id", 1L);
            return c;
        });

        var resp = service.criar();

        assertEquals(1L, resp.id());
        assertTrue(resp.itens().isEmpty());
        assertEquals(new BigDecimal("0.00"), resp.total());
    }

    @Test
    void buscarDeveRetornarCarrinhoQuandoExistir() {
        Carrinho carrinho = carrinhoComId(1L);
        when(carrinhos.findById(1L)).thenReturn(Optional.of(carrinho));

        var resp = service.buscar(1L);

        assertEquals(1L, resp.id());
        assertEquals(new BigDecimal("0.00"), resp.total());
    }

    @Test
    void buscarInexistenteDeveLancarResourceNotFoundException() {
        when(carrinhos.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.buscar(99L));
    }

    @Test
    void adicionarItemDeveValidarNoCatalogoECalcularTotal() {
        Carrinho carrinho = carrinhoComId(1L);
        when(carrinhos.findById(1L)).thenReturn(Optional.of(carrinho));

        ProdutoCatalogo produto = mock(ProdutoCatalogo.class);
        when(produto.nome()).thenReturn("Camiseta");
        when(produto.preco()).thenReturn(new BigDecimal("30.00"));
        when(catalogo.buscarProduto(10L)).thenReturn(produto);

        when(calculadora.calcular("Camiseta", 2, new BigDecimal("30.00"), null))
                .thenReturn(new ItemCalculado("Camiseta", 2, new BigDecimal("30.00"), new BigDecimal("60.00"), null));

        var resp = service.adicionarItem(1L, new ItemCarrinhoRequest(10L, 2));

        assertEquals(1, resp.itens().size());
        assertEquals(10L, resp.itens().get(0).produtoId());
        assertEquals(new BigDecimal("60.00"), resp.total());
        verify(catalogo, times(2)).buscarProduto(10L);
    }

    @Test
    void alterarQuantidadeDeveAtualizarItemERecalcularTotal() {
        Carrinho carrinho = carrinhoComId(1L);
        carrinho.adicionarOuSomar(10L, 1);
        when(carrinhos.findById(1L)).thenReturn(Optional.of(carrinho));

        ProdutoCatalogo produto = mock(ProdutoCatalogo.class);
        when(produto.nome()).thenReturn("Camiseta");
        when(produto.preco()).thenReturn(new BigDecimal("30.00"));
        when(catalogo.buscarProduto(10L)).thenReturn(produto);

        when(calculadora.calcular("Camiseta", 3, new BigDecimal("30.00"), null))
                .thenReturn(new ItemCalculado("Camiseta", 3, new BigDecimal("30.00"), new BigDecimal("90.00"), null));

        var resp = service.alterarQuantidade(1L, 10L, 3);

        assertEquals(3, resp.itens().get(0).quantidade());
        assertEquals(new BigDecimal("90.00"), resp.total());
    }

    @Test
    void removerItemDeveExcluirItemEZerarTotal() {
        Carrinho carrinho = carrinhoComId(1L);
        carrinho.adicionarOuSomar(10L, 2);
        when(carrinhos.findById(1L)).thenReturn(Optional.of(carrinho));

        var resp = service.removerItem(1L, 10L);

        assertTrue(resp.itens().isEmpty());
        assertEquals(new BigDecimal("0.00"), resp.total());
    }

    private Carrinho carrinhoComId(Long id) {
        Carrinho carrinho = new Carrinho();
        ReflectionTestUtils.setField(carrinho, "id", id);
        return carrinho;
    }
}
