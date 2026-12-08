package workspeace.lojavirtual.carrinho.controller;


import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import workspeace.lojavirtual.carrinho.dto.AtualizarQuantidadeRequest;
import workspeace.lojavirtual.carrinho.dto.CarrinhoResponse;
import workspeace.lojavirtual.carrinho.dto.ItemCarrinhoRequest;
import workspeace.lojavirtual.carrinho.service.CarrinhoService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/carrinhos")
@RequiredArgsConstructor
@Tag(name = "Carrinho")
public class CarrinhoController {
    private final CarrinhoService service;

    @PostMapping
    public ResponseEntity<CarrinhoResponse> criar(){
        CarrinhoResponse criado = service.criar();
        return ResponseEntity.created(URI.create("/api/v1/carrinhos/" +
                criado.id())).body(criado);
    }
    @GetMapping("/{id}")
    public CarrinhoResponse buscar (@PathVariable Long id){
        return service.buscar(id);

    }
    @PostMapping("/{id}/itens")
    public CarrinhoResponse adicionarItem(@PathVariable Long id,
                                          @Valid @RequestBody ItemCarrinhoRequest request){
        return service.adicionarItem(id, request);
    }
    @PatchMapping("/{id}/itens/{produtoId}")
    public CarrinhoResponse alterarQuantidade(@PathVariable Long id, @PathVariable Long produtoId,                                              @Valid @RequestBody AtualizarQuantidadeRequest request) {
        return service.alterarQuantidade(id, produtoId, request.quantidade());
    }
    @DeleteMapping("/{id}/itens/{produtoId}")
    public CarrinhoResponse removerItem(@PathVariable Long id, @PathVariable Long produtoId){
        return service.removerItem(id, produtoId);
    }

}
