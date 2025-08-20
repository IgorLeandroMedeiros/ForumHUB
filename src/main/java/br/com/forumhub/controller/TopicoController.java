package br.com.forumhub.controller;
import br.com.forumhub.dto.AtualizacaoTopicoDTO;
import br.com.forumhub.dto.TopicoDTO;
import br.com.forumhub.model.Topico;
import br.com.forumhub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService service;

    public TopicoController(TopicoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Topico> criarTopico(@RequestBody @Valid TopicoDTO dto) {
        return ResponseEntity.ok(service.criarTopico(dto));
    }

    @GetMapping
    public ResponseEntity<List<Topico>> listarTopicos() {
        return ResponseEntity.ok(service.listarTopicos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> detalharTopico(@PathVariable Long id) {
        return service.detalharTopico(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> atualizarTopico(@PathVariable Long id, @RequestBody @Valid AtualizacaoTopicoDTO dto) {
        return ResponseEntity.ok(service.atualizarTopico(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTopico(@PathVariable Long id) {
        service.deletarTopico(id);
        return ResponseEntity.noContent().build();
    }
}
