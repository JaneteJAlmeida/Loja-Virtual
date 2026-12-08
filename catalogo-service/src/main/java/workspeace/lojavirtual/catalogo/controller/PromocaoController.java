package workspeace.lojavirtual.catalogo.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import workspeace.lojavirtual.catalogo.dto.PromocaoResponse;
import workspeace.lojavirtual.catalogo.repository.PromocaoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/v1/promocoes")
@RequiredArgsConstructor
@Tag(name = "Promocoes")
public class PromocaoController {
    private final PromocaoRepository promocoes;

    @GetMapping
    public List<PromocaoResponse> listar() {
        return promocoes.findAll().stream()
                .map(p -> new PromocaoResponse(
                        p.getCodigo(),
                        p.getNome(),
                        p.getQuantidadeLote(),
                        p.getQuantidadePaga(),
                        p.getValorLote()))
                .toList();
    }

}

