package workspeace.lojavirtual.carrinho.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean
    RestClient catalogoRestClient(RestClient.Builder builder, @Value("${catalogo.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
