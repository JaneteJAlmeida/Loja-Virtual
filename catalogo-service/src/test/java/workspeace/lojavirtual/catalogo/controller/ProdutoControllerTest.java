package workspeace.lojavirtual.catalogo.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import workspeace.lojavirtual.catalogo.dto.ProdutoRequest;
import workspeace.lojavirtual.catalogo.dto.ProdutoResponse;
import workspeace.lojavirtual.catalogo.service.ProdutoService;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProdutoControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ProdutoService service;

    @InjectMocks
    private ProdutoController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void criarDeveRetornar201ComProdutoCriado() throws Exception {
        ProdutoResponse resposta = new ProdutoResponse(1L, "Camiseta", new BigDecimal("50.00"), null);
        when(service.criar(any(ProdutoRequest.class))).thenReturn(resposta);

        String json = """
                {
                  "nome": "Camiseta",
                  "preco": 50.00,
                  "promocaoCodigo": null
                }
                """;

        mockMvc.perform(post("/api/v1/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Camiseta"));

        verify(service).criar(any(ProdutoRequest.class));
    }

    @Test
    void listarDeveRetornar200ComListaDeProdutos() throws Exception {
        ProdutoResponse p = new ProdutoResponse(1L, "Camiseta", new BigDecimal("50.00"), null);
        when(service.listar()).thenReturn(List.of(p));

        mockMvc.perform(get("/api/v1/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].nome").value("Camiseta"));

        verify(service).listar();
    }

    @Test
    void buscarDeveRetornar200ComProduto() throws Exception {
        ProdutoResponse p = new ProdutoResponse(1L, "Camiseta", new BigDecimal("50.00"), null);
        when(service.buscar(1L)).thenReturn(p);

        mockMvc.perform(get("/api/v1/produtos/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Camiseta"));

        verify(service).buscar(1L);
    }

    @Test
    void atualizarDeveRetornar200ComProdutoAtualizado() throws Exception {
        ProdutoResponse atualizado = new ProdutoResponse(1L, "Camiseta Polo", new BigDecimal("75.00"), null);
        when(service.atualizar(eq(1L), any(ProdutoRequest.class))).thenReturn(atualizado);

        String json = """
                {
                  "nome": "Camiseta Polo",
                  "preco": 75.00,
                  "promocaoCodigo": null
                }
                """;

        mockMvc.perform(put("/api/v1/produtos/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Camiseta Polo"))
                .andExpect(jsonPath("$.preco").value(75.00));

        verify(service).atualizar(eq(1L), any(ProdutoRequest.class));
    }

    @Test
    void removerDeveRetornar204() throws Exception {
        mockMvc.perform(delete("/api/v1/produtos/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(service).remover(1L);
    }
}
