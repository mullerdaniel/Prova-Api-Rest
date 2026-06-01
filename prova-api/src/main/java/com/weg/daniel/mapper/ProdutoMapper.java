package com.weg.daniel.mapper;

import com.weg.daniel.dto.Request.ProdutoRequestDto;
import com.weg.daniel.dto.Response.ProdutoResponseDto;
import com.weg.daniel.model.Produto;

public class ProdutoMapper {
    
    public Produto toEntity(ProdutoRequestDto dto) {
        Produto produto = new Produto();

        produto.setNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.setPreco(dto.preco());

        return produto;
    }


    public ProdutoResponseDto toResponse(Produto produto) {
        return new ProdutoResponseDto(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getDataCadastro(),
            produto.getCategoria().getNome()
        );
    }
}
