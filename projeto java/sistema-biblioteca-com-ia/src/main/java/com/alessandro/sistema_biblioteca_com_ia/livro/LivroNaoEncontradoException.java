package com.alessandro.sistema_biblioteca_com_ia.livro;

public class LivroNaoEncontradoException extends RuntimeException{

    public LivroNaoEncontradoException(Long id){
        super("Livro nao encontrado: " + id);
    }

}
