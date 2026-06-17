package com.example.gestionebibliotecafinal.service;

import com.example.gestionebibliotecafinal.dto.LibroDTO;

import java.util.List;

public interface LibroService {

    List<LibroDTO> getAll();

    String create(LibroDTO dto);

    LibroDTO getById(Long id);

    String deleteById(Long id);

    String modify(Long id, LibroDTO dto);

    LibroDTO getByIsbn(String isbn);

    List<LibroDTO> getByTitolo(String titolo);

    List<LibroDTO> getByAutore(String autore);
}