package workspeace.lojavirtual.catalogo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import workspeace.lojavirtual.catalogo.domain.Promocao;
import workspeace.lojavirtual.catalogo.repository.PromocaoRepository;

import java.math.BigDecimal;
import java.util.List;


@Component
@RequiredArgsConstructor
public class PromocaoDataLoader implements ApplicationRunner {
    private final PromocaoRepository promocoes;

    @Override
    public void run(ApplicationArguments args) {
        List.of(
                new Promocao("LEVE_2_PAGUE_1", "Leve 2 e Pague 1", 2, 1, null),
                new Promocao("TRES_POR_10", "3 por R$ 10,00", 3, 3, new BigDecimal("10.00"))
        ).forEach(p -> { if (!promocoes.existsById(p.getCodigo())) promocoes.save(p); });
    }

}
