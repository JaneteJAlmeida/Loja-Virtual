package workspeace.lojavirtual.carrinho.dto;

import jakarta.validation.constraints.Min;

public record AtualizarQuantidadeRequest(
        @Min(value = 1, message = "quantidade deve ser maior que zero")
        int quantidade
) {}