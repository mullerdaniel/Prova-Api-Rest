package com.weg.daniel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weg.daniel.dto.Response.CategoriaResponseDto;
import com.weg.daniel.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {


    void deleteById(Long id);

    CategoriaResponseDto save(CategoriaResponseDto response);


    
}
