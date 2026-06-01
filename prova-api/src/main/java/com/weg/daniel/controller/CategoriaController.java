package com.weg.daniel.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weg.daniel.dto.Request.CategoriaRequestDto;
import com.weg.daniel.dto.Response.CategoriaResponseDto;
import com.weg.daniel.model.Categoria;
import com.weg.daniel.repository.CategoriaRepository;
import com.weg.daniel.service.CategoriaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
public class CategoriaController {


    private final CategoriaService categoriaService;


    @PostMapping
    public ResponseEntity<Categoria> criarCategoria (
        @RequestBody CategoriaRequestDto dto
    ){
        return ResponseEntity.status(HttpStatus.CREATED)
                    .body(categoriaService.criarCategoria(dto));
    }


    @GetMapping
    public ResponseEntity<List<CategoriaResponseDto>> listarTodos() {
        return ResponseEntity.status(HttpStatus.OK)
        .body(categoriaService.listarTodasCategorias());
    }



    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> buscarPorId (
        @PathVariable Long id
    ){
        return ResponseEntity.status(HttpStatus.OK)
        .body(categoriaService.buscarCategoriaPorId(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> atualizarCategoria(
        @PathVariable Long id,
        @RequestBody CategoriaRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
        .body(categoriaService.atualizarCategoria(id, dto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<CategoriaResponseDto> deletarCategoria(
        @PathVariable Long id
    ) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    
    
}
