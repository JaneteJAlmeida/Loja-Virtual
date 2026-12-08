package workspeace.lojavirtual.carrinho.domain;

import org.junit.jupiter.api.Test;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class CarrinhoTest {

    @Test
    void adicionarOuSomarDeveAdicionarNovoItemQuandoProdutoNaoExistir() {
        Carrinho carrinho = new Carrinho();

        carrinho.adicionarOuSomar(10L, 2);

        assertEquals(1, carrinho.getItens().size());
        ItemCarrinho item = carrinho.getItens().get(0);
        assertEquals(10L, item.getProdutoId());
        assertEquals(2, item.getQuantidade());
        assertSame(carrinho, item.getCarrinho());
    }

    @Test
    void adicionarOuSomarDeveSomarQuantidadeQuandoProdutoJaExistir() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarOuSomar(10L, 2);
        carrinho.adicionarOuSomar(20L, 1);

        carrinho.adicionarOuSomar(10L, 3);

        assertEquals(2, carrinho.getItens().size());
        assertEquals(5, carrinho.getItens().get(0).getQuantidade());
        assertEquals(1, carrinho.getItens().get(1).getQuantidade());
    }

    @Test
    void alterarQuantidadeDeveAtualizarQuantidadeDoItemExistente() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarOuSomar(10L, 2);

        carrinho.alterarQuantidade(10L, 7);

        assertEquals(7, carrinho.getItens().get(0).getQuantidade());
    }

    @Test
    void alterarQuantidadeDeveLancarExcecaoQuandoProdutoNaoEstiverNoCarrinho() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarOuSomar(10L, 2);

        assertThrows(ResourceNotFoundException.class,
                () -> carrinho.alterarQuantidade(99L, 5));
    }

    @Test
    void removerItemDeveExcluirItemExistenteDoCarrinho() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarOuSomar(10L, 2);
        carrinho.adicionarOuSomar(20L, 1);

        carrinho.removerItem(10L);

        assertEquals(1, carrinho.getItens().size());
        assertEquals(20L, carrinho.getItens().get(0).getProdutoId());
    }

    @Test
    void removerItemDeveLancarExcecaoQuandoProdutoNaoEstiverNoCarrinho() {
        Carrinho carrinho = new Carrinho();

        assertThrows(ResourceNotFoundException.class,
                () -> carrinho.removerItem(99L));
    }
}
