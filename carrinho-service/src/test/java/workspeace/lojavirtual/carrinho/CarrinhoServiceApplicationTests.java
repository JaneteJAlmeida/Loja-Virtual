package workspeace.lojavirtual.carrinho;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.Mockito.mockStatic;

@SpringBootTest(classes = CarrinhoServiceApplication.class)
class CarrinhoServiceApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void mainDeveIniciarAplicacao() {
        try (MockedStatic<SpringApplication> mocked = mockStatic(SpringApplication.class)) {
            CarrinhoServiceApplication.main(new String[]{});
            mocked.verify(() -> SpringApplication.run(CarrinhoServiceApplication.class, new String[]{}));
        }
    }
}
