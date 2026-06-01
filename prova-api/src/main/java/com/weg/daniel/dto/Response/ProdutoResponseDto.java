package com.weg.daniel.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.cglib.core.Local;

public record ProdutoResponseDto(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    LocalDate dataCadastro,
    String categoria
) {
    
}
