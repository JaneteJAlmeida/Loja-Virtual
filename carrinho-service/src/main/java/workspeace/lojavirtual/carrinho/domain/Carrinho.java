package workspeace.lojavirtual.carrinho.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carrinhos")
@Getter
@NoArgsConstructor
public class Carrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemCarrinho> itens = new ArrayList<>();

    public void adicionarOuSomar(Long produtoId, int quantidade) {
        itens.stream()
                .filter(i -> i.getProdutoId().equals(produtoId))
                .findFirst()
                .ifPresentOrElse(
                        i -> i.somar(quantidade),
                        () -> {
                            ItemCarrinho novo = new ItemCarrinho(produtoId, quantidade);
                            novo.setCarrinho(this);
                            itens.add(novo);
                        }
                );
    }

    public void alterarQuantidade(Long produtoId, int quantidade) {
        buscarItem(produtoId).setQuantidade(quantidade);
    }

    public void removerItem(Long produtoId) {
        itens.remove(buscarItem(produtoId));
    }

    private ItemCarrinho buscarItem(Long produtoId) {
        return itens.stream()
                .filter(i -> i.getProdutoId().equals(produtoId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Produto " + produtoId + " não está no carrinho"));

    }
}
