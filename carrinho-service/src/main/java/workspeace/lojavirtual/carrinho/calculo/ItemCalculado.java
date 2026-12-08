package workspeace.lojavirtual.carrinho.calculo;

import java.math.BigDecimal;

public record ItemCalculado(String nome, int quantidade, BigDecimal precoUnitario,
                            BigDecimal subtotal, String promocaoAplicada) {}

