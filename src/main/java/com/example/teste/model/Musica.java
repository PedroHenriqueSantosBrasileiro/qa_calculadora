package com.example.teste.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMusica;

    @Column(nullable = false)
    private String nomeMusica;

    @Column(nullable = false)
    private Integer anoLancamento;

    private String nomeAlbum;
}
