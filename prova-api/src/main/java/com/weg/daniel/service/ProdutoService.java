package com.weg.daniel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weg.daniel.dto.Request.ProdutoRequestDto;
import com.weg.daniel.dto.Response.ProdutoResponseDto;
import com.weg.daniel.mapper.ProdutoMapper;
import com.weg.daniel.model.Categoria;
import com.weg.daniel.model.Produto;
import com.weg.daniel.repository.CategoriaRepository;
import com.weg.daniel.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;
    private final CategoriaRepository categoriaRepository;


    // LISTAR TODOS OS PRODUTOS
    public List<ProdutoResponseDto> listarTodasCategorias() {
        return produtoRepository.findAll().stream().map(produtoMapper::toResponse).toList();
    }

    
    // BUSCAR PRODUTOS POR ID
    public ProdutoResponseDto buscarProdutoPorId(Long id) {
        return produtoMapper.toResponse(
            produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado!"))
        );
    }


    // ATUALIZAR PRODUTO
    public ProdutoResponseDto atualizarProduto(Long id, ProdutoRequestDto dto) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado!"));

        Categoria categoria = categoriaRepository.findById(dto.categoriaId()).orElseThrow(() -> new RuntimeException("Categoria não encontrado!"));

        produto.setNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.setPreco(dto.preco());
        produto.setCategoria(categoria);

        return produtoMapper.toResponse(
            produtoRepository.save(produto)
        );
    }


    // DELETAR PRODUTO
    public void deletarProduto(Long id) {
        buscarProdutoPorId(id);

        produtoRepository.deleteById(id);
    }
}
