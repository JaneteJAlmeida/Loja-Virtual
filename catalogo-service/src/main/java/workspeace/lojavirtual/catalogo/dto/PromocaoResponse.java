package workspeace.lojavirtual.catalogo.dto;

import java.math.BigDecimal;

public record  PromocaoResponse(String codigo, String nome,
               int quantidadeLote, int quantidadePaga, BigDecimal valorLote) { }
