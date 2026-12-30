package com.alessandro.sistema_biblioteca_com_ia.livro;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<LivroResponse> listar(){
        return livroRepository.findAll().stream()
        .map(LivroResponse::from)
        .toList();
    }

    @Transactional(readOnly = true)
    public LivroResponse buscarPorId(Long id){
        return LivroResponse.from(buscarEntidade(id));
    }

    public LivroResponse criar(LivroRequest request){
        if (livroRepository.existsByIsbn(request.isbn())) {
            throw new IsbnJaCadastradoException(request.isbn());
        }

        Livro livro = new Livro(request.titulo(), request.autor(), request.isbn(), request.ano());
        return LivroResponse.from(livroRepository.save(livro));
    }

    public LivroResponse atualizar(Long id, LivroRequest request){
        Livro livro = buscarEntidade(id);
        if (livroRepository.existsByIsbnAndIdNot(request.isbn(), id)) {
            throw new IsbnJaCadastradoException(request.isbn());
        }

        livro.setTitulo(request.titulo());
        livro.setAutor(request.autor());
        livro.setIsbn(request.isbn());
        livro.setAno(request.ano());
        return LivroResponse.from(livro);
    }

    public void apagar(Long id){
        Livro livro = buscarEntidade(id);
        livroRepository.delete(livro);
    }

    public Livro buscarEntidade(Long id){
        return livroRepository.findById(id).orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

}
