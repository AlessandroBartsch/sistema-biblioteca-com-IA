package com.alessandro.sistema_biblioteca_com_ia.livro;

public class IsbnJaCadastradoException extends RuntimeException{

    public IsbnJaCadastradoException(String isbn){
        super("ISBN ja cadastrado: " + isbn);
    }

}
