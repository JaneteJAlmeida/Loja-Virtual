package workspeace.lojavirtual.carrinho.client;

import java.math.BigDecimal;

public record ProdutoCatalogo
        (Long id, String nome, BigDecimal preco, PromocaoCatalogo promocao) {}

