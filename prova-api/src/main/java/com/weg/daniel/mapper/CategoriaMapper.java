package com.weg.daniel.mapper;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.weg.daniel.dto.Request.CategoriaRequestDto;
import com.weg.daniel.dto.Response.CategoriaResponseDto;
import com.weg.daniel.model.Categoria;

public class CategoriaMapper {
    
    public Categoria toEntity(CategoriaResponseDto dto) {
        Categoria categoria = new Categoria();
        
        categoria.setNome(dto.nome());

        return categoria;
    }



    public CategoriaResponseDto toResponse(Categoria categoria) {
        return new CategoriaResponseDto(
            categoria.getId(),
            categoria.getNome()
        );
    }



    public CategoriaResponseDto toResponse(CategoriaRequestDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toResponse'");
    }


}
