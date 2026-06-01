package com.weg.daniel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weg.daniel.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
}
