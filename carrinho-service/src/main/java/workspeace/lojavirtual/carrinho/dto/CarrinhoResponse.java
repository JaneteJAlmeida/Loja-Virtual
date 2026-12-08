package workspeace.lojavirtual.carrinho.dto;

import java.math.BigDecimal;
import java.util.List;

public record CarrinhoResponse(Long id, List<ItemCarrinhoResponse> itens, BigDecimal total) {
}
