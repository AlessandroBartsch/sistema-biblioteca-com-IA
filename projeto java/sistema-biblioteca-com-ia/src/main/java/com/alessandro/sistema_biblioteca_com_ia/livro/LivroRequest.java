package com.alessandro.sistema_biblioteca_com_ia.livro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LivroRequest(
    @NotBlank String titulo,
    @NotBlank String autor,
    @NotBlank String isbn,
    @NotNull Integer ano
) {
}
