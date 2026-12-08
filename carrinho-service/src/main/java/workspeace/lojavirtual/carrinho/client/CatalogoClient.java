package workspeace.lojavirtual.carrinho.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;
import workspeace.lojavirtual.carrinho.exception.ServicoIndisponivelException;

@Component
@RequiredArgsConstructor
public class CatalogoClient {

    private final RestClient catalogoRestClient;

    public ProdutoCatalogo buscarProduto(Long id) {
        try {
            return catalogoRestClient.get()
                    .uri("/api/v1/produtos/{id}", id)
                    .retrieve()
                    .body(ProdutoCatalogo.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResourceNotFoundException("Produto não encontrado no catálogo: " + id);
        } catch (RestClientException e) {
            throw new ServicoIndisponivelException("Catálogo indisponível no momento", e);
        }
    }
}
