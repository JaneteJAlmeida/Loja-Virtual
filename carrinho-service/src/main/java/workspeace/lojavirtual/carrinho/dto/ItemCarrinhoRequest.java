package workspeace.lojavirtual.carrinho.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemCarrinhoRequest(
        @NotNull(message = "produtoId é obrigatório")
        Long produtoId,

        @Min(value = 1, message = "quantidade deve ser maior que zero")
        int quantidade
) {

}
