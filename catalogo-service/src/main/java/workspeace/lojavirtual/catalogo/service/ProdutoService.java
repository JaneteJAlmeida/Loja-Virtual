package workspeace.lojavirtual.catalogo.service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import workspeace.lojavirtual.catalogo.domain.Produto;
import workspeace.lojavirtual.catalogo.domain.Promocao;
import workspeace.lojavirtual.catalogo.dto.ProdutoRequest;
import workspeace.lojavirtual.catalogo.dto.ProdutoResponse;
import workspeace.lojavirtual.catalogo.dto.PromocaoResponse;
import workspeace.lojavirtual.catalogo.exception.ResourceNotFoundException;
import workspeace.lojavirtual.catalogo.repository.ProdutoRepository;
import workspeace.lojavirtual.catalogo.repository.PromocaoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository produtos;
    private final PromocaoRepository promocoes;

    @Transactional
    public ProdutoResponse criar(ProdutoRequest request) {
        Produto produto = new Produto();
        aplicar(produto, request);
        return toResponse(produtos.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponse> listar() {
        return produtos.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = obter(id);
        aplicar(produto, request);
        return toResponse(produto);
    }

    @Transactional
    public void remover(Long id) {
        produtos.delete(obter(id));
    }

    private void aplicar(Produto produto, ProdutoRequest request) {
        produto.setNome(request.nome().trim());
        produto.setPreco(request.preco());
        produto.setPromocao(resolverPromocao(request.promocaoCodigo()));
    }

    private Promocao resolverPromocao(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return null;
        }
        return promocoes.findById(codigo)
                .orElseThrow(() -> new ResourceNotFoundException("Promoção não encontrada: " + codigo));
    }

    private Produto obter(Long id) {
        return produtos.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
    }

    private ProdutoResponse toResponse(Produto p) {
        PromocaoResponse promo = p.getPromocao() == null ? null : new PromocaoResponse(
                p.getPromocao().getCodigo(), p.getPromocao().getNome(), p.getPromocao().getQuantidadeLote(),
                p.getPromocao().getQuantidadePaga(), p.getPromocao().getValorLote());
        return new ProdutoResponse(p.getId(), p.getNome(), p.getPreco(), promo);
    }

}
