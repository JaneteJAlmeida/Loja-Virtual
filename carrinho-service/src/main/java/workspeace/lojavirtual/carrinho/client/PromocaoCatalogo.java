package workspeace.lojavirtual.carrinho.client;

import java.math.BigDecimal;

public record PromocaoCatalogo
    (String codigo, String nome, int quantidadeLote, int quantidadePaga, BigDecimal valorLote) {}
