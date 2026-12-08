package workspeace.lojavirtual.carrinho.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemCarrinhoTest {

    @Test
    void construtorComParametrosDeveInicializarProdutoEQuantidade() {
        ItemCarrinho item = new ItemCarrinho(10L, 3);

        assertNull(item.getId());
        assertNull(item.getCarrinho());
        assertEquals(10L, item.getProdutoId());
        assertEquals(3, item.getQuantidade());
    }

    @Test
    void construtorVazioESettersDevemAtualizarTodosOsCampos() {
        Carrinho carrinho = new Carrinho();
        ItemCarrinho item = new ItemCarrinho();

        item.setId(1L);
        item.setCarrinho(carrinho);
        item.setProdutoId(25L);
        item.setQuantidade(4);

        assertEquals(1L, item.getId());
        assertSame(carrinho, item.getCarrinho());
        assertEquals(25L, item.getProdutoId());
        assertEquals(4, item.getQuantidade());
    }

    @Test
    void somarDeveIncrementarQuantidadeAtual() {
        ItemCarrinho item = new ItemCarrinho(10L, 2);

        item.somar(5);

        assertEquals(7, item.getQuantidade());
    }
}
