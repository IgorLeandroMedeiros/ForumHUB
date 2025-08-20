package br.com.forumhub.dto;



import jakarta.validation.constraints.NotBlank;

public record AtualizacaoTopicoDTO(
        @NotBlank String titulo,
        @NotBlank String mensagem
) {}
