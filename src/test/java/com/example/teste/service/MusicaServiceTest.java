package com.example.teste.service;

import com.example.teste.dto.MusicaRequestDTO;
import com.example.teste.model.Musica;
import com.example.teste.repository.MusicaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MusicaServiceTest {

    @Mock
    MusicaRepository musicaRepository;

    @InjectMocks
    MusicaService musicaService;

    Musica musica;

    @BeforeEach
    public void setUp() {
        musica = new Musica();
    }

    @Test
    void deveInserirMusica() {
        MusicaRequestDTO requestDTO = new MusicaRequestDTO("Bohemian Rhapsody", 1975, "A Night at the Opera");

        when(musicaRepository.existsByNomeMusica(requestDTO.nomeMusica())).thenReturn(false);
        when(musicaRepository.save(any(Musica.class))).thenReturn(musica);

        Musica musicaAdicionada = musicaService.insertMusica(requestDTO);

        assertNotNull(musicaAdicionada);
        assertEquals("Bohemian Rhapsody",musicaAdicionada.getNomeMusica());
        assertEquals(1975,musicaAdicionada.getAnoLancamento());
        assertEquals("A Night at the Opera",musicaAdicionada.getNomeAlbum());

        verify(musicaRepository).existsByNomeMusica(requestDTO.nomeMusica());
        verify(musicaRepository).save(any(Musica.class));
    }
}
