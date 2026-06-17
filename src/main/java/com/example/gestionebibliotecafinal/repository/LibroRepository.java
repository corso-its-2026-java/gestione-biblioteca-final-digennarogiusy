package com.example.gestionebibliotecafinal.repository;

import com.example.gestionebibliotecafinal.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long>{

}