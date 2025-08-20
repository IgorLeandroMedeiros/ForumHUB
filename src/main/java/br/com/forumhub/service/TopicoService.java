package br.com.forumhub.service;
import br.com.forumhub.dto.AtualizacaoTopicoDTO;
import br.com.forumhub.dto.TopicoDTO;
import br.com.forumhub.model.Topico;
import br.com.forumhub.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicoService {

    private final TopicoRepository repository;

    public TopicoService(TopicoRepository repository) {
        this.repository = repository;
    }

    public Topico criarTopico(TopicoDTO dto) {
        Optional<Topico> existente = repository.findByTituloAndMensagem(dto.titulo(), dto.mensagem());
        if (existente.isPresent()) throw new RuntimeException("Tópico duplicado!");
        Topico topico = new Topico(titulo, mensagem, autor, curso, dataCriacao, status, outroCampo);
        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());
        topico.setAutor(dto.autor());
        topico.setCurso(dto.curso());
        return repository.save(topico);
    }

    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    public Optional<Topico> detalharTopico(Long id) {
        return repository.findById(id);
    }

    public Topico atualizarTopico(Long id, AtualizacaoTopicoDTO dto) {
        Topico topico = repository.findById(id).orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
        topico.setTitulo(dto.titulo());
        topico.setMensagem(dto.mensagem());
        return repository.save(topico);
    }

    public void deletarTopico(Long id) {
        Topico topico = repository.findById(id).orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
        repository.delete(topico);
    }
}
