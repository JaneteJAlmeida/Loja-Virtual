package workspeace.lojavirtual.catalogo.dto;

import java.math.BigDecimal;

public record ProdutoResponse(Long id, String nome,
              BigDecimal  preco, PromocaoResponse promocao) { }

