package com.example.teste.dto;

public record MusicaResponseDTO(
        Integer id,
        String nomeMusica,
        Integer anoLancamento,
        String nomeAlbum
) {
}
