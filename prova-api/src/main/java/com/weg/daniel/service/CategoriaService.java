package com.weg.daniel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weg.daniel.dto.Request.CategoriaRequestDto;
import com.weg.daniel.dto.Response.CategoriaResponseDto;
import com.weg.daniel.mapper.CategoriaMapper;
import com.weg.daniel.mapper.ProdutoMapper;
import com.weg.daniel.model.Categoria;
import com.weg.daniel.repository.CategoriaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaMapper categoriaMapper;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper produtoMapper;


    // CRIAR CATEGORIA
    public Categoria criarCategoria(CategoriaRequestDto dto) {
        return categoriaMapper.toEntity(
            categoriaRepository.save(
                categoriaMapper.toResponse(dto)
            ));
    }


    // BUSCAR CATEGORIA POR ID
    public CategoriaResponseDto buscarCategoriaPorId(Long id) {
        return categoriaMapper.toResponse(
            categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria nao encontrada!"))
        );
    }


    // LISTAR TODAS AS CATEGORIAS
    public List<CategoriaResponseDto> listarTodasCategorias() {
        return categoriaRepository.findAll().stream().map(categoriaMapper::toResponse).toList();
    }


    // ATUALIZAR CATEGORIA
    public CategoriaResponseDto atualizarCategoria(Long id, CategoriaRequestDto dto) {
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));

        categoria.setNome(dto.nome());

        return categoriaMapper.toResponse(
            categoriaRepository.save(categoria)
        );
    }


    // DELETAR CATEGORIA
    public void deletarCategoria(Long id) {
        buscarCategoriaPorId(id);

        categoriaRepository.deleteById(id);
    }

    
}
