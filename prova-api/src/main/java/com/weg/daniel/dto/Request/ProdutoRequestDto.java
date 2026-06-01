package com.weg.daniel.dto.Request;

import java.math.BigDecimal;

public record ProdutoRequestDto(
    String nome,
    String descricao,
    BigDecimal preco,
    Long categoriaId
) {
    
}
