package workspeace.lojavirtual.carrinho.dto;

import java.math.BigDecimal;

public record  ItemCarrinhoResponse (Long produtoId, String nome,
                                     int quantidade, BigDecimal precoUnitario, BigDecimal subtotal,
                                     String promocao) {

}
