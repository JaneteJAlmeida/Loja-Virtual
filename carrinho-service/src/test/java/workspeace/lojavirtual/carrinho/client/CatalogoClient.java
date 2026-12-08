package workspeace.lojavirtual.carrinho.client;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;
import workspeace.lojavirtual.carrinho.exception.ServicoIndisponivelException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

class CatalogoClientTest {

    private MockRestServiceServer server;
    private CatalogoClient client;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder().baseUrl("http://localhost:8081");
        server = MockRestServiceServer.bindTo(builder).build();
        client = new CatalogoClient(builder.build());
    }

    @Test
    void buscarProdutoDeveRetornarProdutoQuandoExistir() {
        String json = """
                {
                  "id": 10,
                  "nome": "Camiseta",
                  "preco": 50.00,
                  "promocao": {
                    "codigo": "TRES_POR_10",
                    "nome": "3 por R$ 10",
                    "quantidadeLote": 3,
                    "quantidadePaga": 2,
                    "valorLote": 10.00
                  }
                }
                """;

        server.expect(requestTo("http://localhost:8081/api/v1/produtos/10"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));

        ProdutoCatalogo produto = client.buscarProduto(10L);

        assertEquals(10L, produto.id());
        assertEquals("Camiseta", produto.nome());
        assertEquals(new BigDecimal("50.00"), produto.preco());
        assertNotNull(produto.promocao());
        assertEquals("TRES_POR_10", produto.promocao().codigo());
    }


    @Test
    void buscarProdutoDeveLancarResourceNotFoundQuandoRetornar404() {
        server.expect(requestTo("http://localhost:8081/api/v1/produtos/99"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThrows(ResourceNotFoundException.class, () -> client.buscarProduto(99L));
    }

    @Test
    void buscarProdutoDeveLancarServicoIndisponivelQuandoOcorrerErroServidor() {
        server.expect(requestTo("http://localhost:8081/api/v1/produtos/10"))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withServerError());

        assertThrows(ServicoIndisponivelException.class, () -> client.buscarProduto(10L));
    }
}
