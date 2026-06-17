package com.example.gestionebibliotecafinal.controller;

import com.example.gestionebibliotecafinal.dto.LibroDTO;
import com.example.gestionebibliotecafinal.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libri")
public class LibroController {
    @Autowired
    LibroService service;

    @GetMapping("/get-all")
    public List<LibroDTO> getAll(){
        return service.getAll();
    }

    @PostMapping("/crea-libro")
    public String create(@RequestBody LibroDTO dto){
        return service.create(dto);
    }

    @GetMapping("/get-by-id/{id}")
    public LibroDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public String deleteById(@PathVariable Long id){
        return service.deleteById(id);
    }

    @PutMapping("/modify/{id}")
    public String modify(@PathVariable Long id, @RequestBody LibroDTO dto){
        return service.modify(id, dto);
    }

    @GetMapping("/get-by-isbn/{isbn}")
    public LibroDTO getByIsbn(@PathVariable String isbn){
        return service.getByIsbn(isbn);
    }

    @GetMapping("/get-by-titolo/{titolo}")
    public List<LibroDTO> getByTitolo(@PathVariable String titolo){
        return service.getByTitolo(titolo);
    }

    @GetMapping("/get-by-autore/{autore}")
    public List<LibroDTO> getByAutore(@PathVariable String autore){
        return service.getByAutore(autore);
    }
}