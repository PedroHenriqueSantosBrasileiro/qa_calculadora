package com.example.teste.service;

import com.example.teste.dto.MusicaRequestDTO;
import com.example.teste.dto.MusicaResponseDTO;
import com.example.teste.model.Musica;
import com.example.teste.repository.MusicaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MusicaService {

    @Autowired
    private MusicaRepository musicaRepository;

    @Transactional
    public Musica insertMusica(MusicaRequestDTO dto) {
        Musica musica = new Musica();

        if (!StringUtils.hasText(dto.nomeMusica())) {
            throw new RuntimeException("Campo nomeMusica em branco");
        }

        if (dto.anoLancamento() == null) {
            throw new RuntimeException("Campo anoLancamento em branco");
        }

        if (dto.anoLancamento() > LocalDateTime.now().getYear()) {
            throw new RuntimeException("Ano de lançamento superior ao ano atual");
        }

        if (musicaRepository.existsByNomeMusica(dto.nomeMusica())) {
            throw new RuntimeException("Música já cadastrada");
        }

        musica.setNomeMusica(dto.nomeMusica());
        musica.setAnoLancamento(dto.anoLancamento());
        musica.setNomeAlbum(dto.nomeAlbum());

        musicaRepository.save(musica);

        return musica;
    }

    @Transactional(readOnly = true)
    public List<MusicaResponseDTO> getMusicas(String nomeMusica, Integer anoLancamento, String nomeAlbum) {
        List<Musica> musicas = musicaRepository.findAll();

        return musicas.stream()
                .filter(musica -> nomeMusica == null || musica.getNomeMusica().toLowerCase().contains(nomeMusica.toLowerCase()))
                .filter(musica -> nomeAlbum == null || musica.getNomeAlbum().toLowerCase().contains(nomeAlbum.toLowerCase()))
                .filter(musica -> anoLancamento == null || musica.getAnoLancamento().equals(anoLancamento))
                .map(musica -> new MusicaResponseDTO(
                    musica.getIdMusica(),
                    musica.getNomeMusica(),
                    musica.getAnoLancamento(),
                    musica.getNomeAlbum()))
                .toList();
    }

    @Transactional
    public MusicaResponseDTO updateMusica(Integer id, MusicaRequestDTO dto) {
        Musica musica = musicaRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Música não encontrada"));

        if (StringUtils.hasText(dto.nomeMusica())) {
            if (musicaRepository.countByNomeMusica(dto.nomeMusica()) > 1) {
                throw new RuntimeException("Já possui outra música cadastrada com esse nome");
            }

            musica.setNomeMusica(dto.nomeMusica());
        }

        if (StringUtils.hasText(dto.nomeAlbum())) {
            musica.setNomeAlbum(dto.nomeAlbum());
        }

        if (dto.anoLancamento() != null) {
            if (dto.anoLancamento() > LocalDate.now().getYear()) {
                throw new RuntimeException("Ano de lançamento superior ao ano atual");
            }

            musica.setAnoLancamento(dto.anoLancamento());
        }

        musicaRepository.save(musica);

        return new MusicaResponseDTO(musica.getIdMusica(), musica.getNomeMusica(), musica.getAnoLancamento(), musica.getNomeAlbum());
    }

}
