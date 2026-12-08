package workspeace.lojavirtual.catalogo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProdutoRequest(
    @NotBlank(message = "nome é obrigatorio") String nome,
    @NotNull(message = "preco é obrigatorio")
    @DecimalMin(value = "0.01", message = "preco deve ser maior que zero")
    BigDecimal preco,
    String promocaoCodigo) { }


