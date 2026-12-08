package workspeace.lojavirtual.catalogo.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import workspeace.lojavirtual.catalogo.domain.Promocao;
import workspeace.lojavirtual.catalogo.repository.PromocaoRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class PromocaoControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PromocaoRepository promocoes;

    @InjectMocks
    private PromocaoController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void listarDeveRetornar200ComListaDePromocoes() throws Exception {
        Promocao promo = new Promocao("TRES_POR_10", "3 por R$ 10", 3, 2, new BigDecimal("10.00"));
        when(promocoes.findAll()).thenReturn(List.of(promo));

        mockMvc.perform(get("/api/v1/promocoes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].codigo").value("TRES_POR_10"))
                .andExpect(jsonPath("$[0].nome").value("3 por R$ 10"));
    }
}
