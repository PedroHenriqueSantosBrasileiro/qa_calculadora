package com.example.teste.controller;

import com.example.teste.dto.MusicaRequestDTO;
import com.example.teste.dto.MusicaResponseDTO;
import com.example.teste.model.Musica;
import com.example.teste.service.MusicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/musica")
public class MusicaController {

    @Autowired
    private MusicaService musicaService;

    @PostMapping
    public ResponseEntity<MusicaResponseDTO> insertMusica(@RequestBody MusicaRequestDTO dto){
        Musica musica = musicaService.insertMusica(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().build(musica);

        return ResponseEntity.created(location).body(new MusicaResponseDTO(musica.getIdMusica(),musica.getNomeMusica(),musica.getAnoLancamento(),musica.getNomeAlbum()));
    }

    @GetMapping
    public ResponseEntity<List<MusicaResponseDTO>> getMusicas(@RequestParam (required = false) String nomeMusica, @RequestParam (required = false) Integer anoLancamento, @RequestParam (required = false) String nomeAlbum){
        return ResponseEntity.ok(musicaService.getMusicas(nomeMusica,anoLancamento,nomeAlbum));
    }

    @PutMapping
    public ResponseEntity<MusicaResponseDTO> updateMusica(@RequestParam Integer id, @RequestBody MusicaRequestDTO dto){
        return ResponseEntity.ok(musicaService.updateMusica(id,dto));
    }
}
