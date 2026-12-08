package workspeace.lojavirtual.catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import workspeace.lojavirtual.catalogo.domain.Promocao;

public interface PromocaoRepository extends JpaRepository<Promocao, String> {
}
