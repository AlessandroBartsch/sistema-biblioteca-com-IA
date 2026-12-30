package com.alessandro.sistema_biblioteca_com_ia.livro;

public record LivroResponse(
    Long id,
    String titulo,
    String autor,
    String isbn,
    Integer ano
) {
    public static LivroResponse from(Livro livro) {
        return new LivroResponse(livro.getId(),
        livro.getTitulo(),
        livro.getAutor(),
        livro.getIsbn(),
        livro.getAno());
    }
}
