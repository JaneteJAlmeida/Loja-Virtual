package workspeace.lojavirtual.carrinho.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import workspeace.lojavirtual.carrinho.calculo.CalculadoraPromocao;
import workspeace.lojavirtual.carrinho.calculo.ItemCalculado;
import workspeace.lojavirtual.carrinho.client.CatalogoClient;
import workspeace.lojavirtual.carrinho.client.ProdutoCatalogo;
import workspeace.lojavirtual.carrinho.domain.Carrinho;
import workspeace.lojavirtual.carrinho.domain.ItemCarrinho;
import workspeace.lojavirtual.carrinho.dto.CarrinhoResponse;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoRequest;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoResponse;
import workspeace.lojavirtual.carrinho.exception.ResourceNotFoundException;
import workspeace.lojavirtual.carrinho.repository.CarrinhoRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarrinhoService {

    private final CarrinhoRepository carrinhos;
    private final CatalogoClient catalogo;
    private final CalculadoraPromocao calculadora;

    @Transactional
    public CarrinhoResponse criar() {
        return toResponse(carrinhos.save(new Carrinho()));
    }

    @Transactional(readOnly = true)
    public CarrinhoResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public CarrinhoResponse adicionarItem(Long id, ItemCarrinhoRequest request) {
        Carrinho carrinho = obter(id);
        catalogo.buscarProduto(request.produtoId());
        carrinho.adicionarOuSomar(request.produtoId(), request.quantidade());
        return toResponse(carrinho);
    }

    @Transactional
    public CarrinhoResponse alterarQuantidade(Long id, Long produtoId, int quantidade) {
        Carrinho carrinho = obter(id);
        carrinho.alterarQuantidade(produtoId, quantidade);
        return toResponse(carrinho);
    }

    @Transactional
    public CarrinhoResponse removerItem(Long id, Long produtoId) {
        Carrinho carrinho = obter(id);
        carrinho.removerItem(produtoId);
        return toResponse(carrinho);
    }

    private Carrinho obter(Long id) {
        return carrinhos.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carrinho não encontrado: " + id));
    }

    private CarrinhoResponse toResponse(Carrinho carrinho) {
        List<ItemCarrinhoResponse> itens = carrinho.getItens().stream()
                .map(this::calcularItem)
                .toList();
        BigDecimal total = itens.stream()
                .map(ItemCarrinhoResponse::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
        return new CarrinhoResponse(carrinho.getId(), itens, total);
    }

    private ItemCarrinhoResponse calcularItem(ItemCarrinho item) {
        ProdutoCatalogo produto = catalogo.buscarProduto(item.getProdutoId());
        ItemCalculado calculo = calculadora.calcular(
                produto.nome(), item.getQuantidade(), produto.preco(), produto.promocao());
        return new ItemCarrinhoResponse(
                item.getProdutoId(),
                calculo.nome(),
                calculo.quantidade(),
                calculo.precoUnitario(),
                calculo.subtotal(),
                calculo.promocaoAplicada());
    }
}
