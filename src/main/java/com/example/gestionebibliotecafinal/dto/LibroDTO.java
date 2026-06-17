package com.example.gestionebibliotecafinal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LibroDTO {
    private Long id;
    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private Double prezzo;

    public LibroDTO(String titolo, String autore, String isbn, String categoria, Integer annoPubblicazione, Double prezzo) {}
}