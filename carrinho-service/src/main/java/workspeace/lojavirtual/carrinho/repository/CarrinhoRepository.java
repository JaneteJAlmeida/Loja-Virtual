package workspeace.lojavirtual.carrinho.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import workspeace.lojavirtual.carrinho.domain.Carrinho;


public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {
}
