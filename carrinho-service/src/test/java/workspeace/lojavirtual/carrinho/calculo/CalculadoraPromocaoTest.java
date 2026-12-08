package workspeace.lojavirtual.carrinho.calculo;

import org.junit.jupiter.api.Test;
import workspeace.lojavirtual.carrinho.client.PromocaoCatalogo;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraPromocaoTest {
    private final CalculadoraPromocao calc = new CalculadoraPromocao();
    private final PromocaoCatalogo leve2 = new PromocaoCatalogo("LEVE_2_PAGUE_1", "Leve 2 e Pague 1", 2, 1, null);
    private final PromocaoCatalogo tres10 = new PromocaoCatalogo("TRES_POR_10", "3 por R$ 10,00", 3, 3, new BigDecimal("10.00"));

    @Test
    void exemploDoEnunciado() {
        var a = calc.calcular("A", 3, new BigDecimal("10.00"), tres10);
        var b = calc.calcular("B", 2, new BigDecimal("25.00"), leve2);
        var c = calc.calcular("C", 5, new BigDecimal("20.00"), null);

        assertEquals(new BigDecimal("10.00"), a.subtotal());
        assertEquals(new BigDecimal("25.00"), b.subtotal());
        assertEquals(new BigDecimal("100.00"), c.subtotal());
        assertEquals(new BigDecimal("135.00"),
                a.subtotal().add(b.subtotal()).add(c.subtotal()));
    }

    @Test
    void leve2Pague1comSobra() {
        var r = calc.calcular("B", 3, new BigDecimal("25.00"), leve2);
        assertEquals(new BigDecimal("50.00"), r.subtotal()); // 1 pacote (25) + 1 avulso (25)
    }

    @Test
    void tresPor10comSobra() {
        var r = calc.calcular("A", 4, new BigDecimal("10.00"), tres10);
        assertEquals(new BigDecimal("20.00"), r.subtotal()); // 1 pacote (10) + 1 avulso (10)
    }

    @Test
    void descreveAPromocaoAplicada() {
        var r = calc.calcular("B", 2, new BigDecimal("25.00"), leve2);
        assertEquals("Leve 2 e Pague 1: 1 pacote(s) de 2 + 0 avulso(s)", r.promocaoAplicada());
    }
}
