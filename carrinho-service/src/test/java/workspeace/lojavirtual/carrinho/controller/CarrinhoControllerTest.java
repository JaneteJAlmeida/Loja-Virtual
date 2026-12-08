package workspeace.lojavirtual.carrinho.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import workspeace.lojavirtual.carrinho.dto.CarrinhoResponse;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoRequest;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoResponse;
import workspeace.lojavirtual.carrinho.service.CarrinhoService;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class CarrinhoControllerTest {

    private MockMvc mockMvc;

    @Mock
    private CarrinhoService service;

    @InjectMocks
    private CarrinhoController controller;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void criarDeveRetornar201ComLocationECorpo() throws Exception {
        CarrinhoResponse resposta = new CarrinhoResponse(1L, List.of(), BigDecimal.ZERO);
        when(service.criar()).thenReturn(resposta);

        mockMvc.perform(post("/"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/carrinhos/1"))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.total").value(0));

        verify(service).criar();
    }

    @Test
    void buscarDeveRetornar200ComCarrinho() throws Exception {
        CarrinhoResponse resposta = new CarrinhoResponse(1L, List.of(), new BigDecimal("50.00"));
        when(service.buscar(1L)).thenReturn(resposta);

        mockMvc.perform(get("/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.total").value(50.00));

        verify(service).buscar(1L);
    }

    @Test
    void adicionarItemDeveRetornar200ComCarrinhoAtualizado() throws Exception {
        ItemCarrinhoResponse item = new ItemCarrinhoResponse(
                10L, "Camiseta", 2, new BigDecimal("30.00"), new BigDecimal("60.00"), null);
        CarrinhoResponse resposta = new CarrinhoResponse(1L, List.of(item), new BigDecimal("60.00"));

        when(service.adicionarItem(eq(1L), any(ItemCarrinhoRequest.class))).thenReturn(resposta);

        String json = """
                {
                  "produtoId": 10,
                  "quantidade": 2
                }
                """;

        mockMvc.perform(post("/{id}/itens", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.itens[0].produtoId").value(10L))
                .andExpect(jsonPath("$.total").value(60.00));

        verify(service).adicionarItem(eq(1L), any(ItemCarrinhoRequest.class));
    }

    @Test
    void alterarQuantidadeDeveRetornar200ComCarrinhoAtualizado() throws Exception {
        ItemCarrinhoResponse item = new ItemCarrinhoResponse(
                10L, "Camiseta", 5, new BigDecimal("30.00"), new BigDecimal("150.00"), null);
        CarrinhoResponse resposta = new CarrinhoResponse(1L, List.of(item), new BigDecimal("150.00"));

        when(service.alterarQuantidade(1L, 10L, 5)).thenReturn(resposta);

        String json = """
                {
                  "quantidade": 5
                }
                """;

        mockMvc.perform(patch("/{id}/itens/{produtoId}", 1L, 10L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itens[0].quantidade").value(5))
                .andExpect(jsonPath("$.total").value(150.00));

        verify(service).alterarQuantidade(1L, 10L, 5);
    }

    @Test
    void removerItemDeveRetornar200ComCarrinhoAtualizado() throws Exception {
        CarrinhoResponse resposta = new CarrinhoResponse(1L, List.of(), BigDecimal.ZERO);
        when(service.removerItem(1L, 10L)).thenReturn(resposta);

        mockMvc.perform(delete("/{id}/itens/{produtoId}", 1L, 10L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.itens").isEmpty());

        verify(service).removerItem(1L, 10L);
    }
}
