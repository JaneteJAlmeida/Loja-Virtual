package workspeace.lojavirtual.catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import workspeace.lojavirtual.catalogo.domain.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
