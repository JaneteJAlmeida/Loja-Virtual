package workspeace.lojavirtual.carrinho.calculo;

import org.springframework.stereotype.Component;
import workspeace.lojavirtual.carrinho.client.PromocaoCatalogo;

import java.math.BigDecimal;

@Component
public class CalculadoraPromocao {

    public ItemCalculado calcular(String nome, int quantidade, BigDecimal precoUnitario, PromocaoCatalogo promo) {
        if (promo == null) {
            return new ItemCalculado(nome, quantidade, precoUnitario,
                    precoUnitario.multiply(BigDecimal.valueOf(quantidade)), null);
        }

        int lote = promo.quantidadeLote();
        int pacotes = quantidade / lote;
        int avulsos = quantidade % lote;

        BigDecimal valorPacotes = promo.valorLote() != null
                ? promo.valorLote().multiply(BigDecimal.valueOf(pacotes))
                : precoUnitario.multiply(BigDecimal.valueOf((long) pacotes * promo.quantidadePaga()));

        BigDecimal subtotal = valorPacotes.add(precoUnitario.multiply(BigDecimal.valueOf(avulsos)));
        String descricao = String.format("%s: %d pacote(s) de %d + %d avulso(s)",
                promo.nome(), pacotes, lote, avulsos);

        return new ItemCalculado(nome, quantidade, precoUnitario, subtotal, descricao);
    }
}
