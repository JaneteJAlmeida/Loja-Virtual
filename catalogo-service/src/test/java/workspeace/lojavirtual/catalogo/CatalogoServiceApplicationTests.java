package workspeace.lojavirtual.catalogo;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.Mockito.mockStatic;

@SpringBootTest(classes = CatalogoServiceApplication.class)
class CatalogoServiceApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void mainDeveIniciarAplicacao() {
		try (MockedStatic<SpringApplication> mocked = mockStatic(SpringApplication.class)) {
			CatalogoServiceApplication.main(new String[]{});
			mocked.verify(() -> SpringApplication.run(CatalogoServiceApplication.class, new String[]{}));
		}
	}
}