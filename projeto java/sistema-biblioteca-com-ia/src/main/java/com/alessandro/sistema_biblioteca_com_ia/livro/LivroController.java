package com.alessandro.sistema_biblioteca_com_ia.livro;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

	@GetMapping
	public List<LivroResponse> listar() {
		return livroService.listar();
	}

	@GetMapping("/{id}")
	public LivroResponse buscarPorId(@PathVariable Long id) {
		return livroService.buscarPorId(id);
	}

	@PostMapping
	public ResponseEntity<LivroResponse> criar(@Valid @RequestBody LivroRequest request) {
		LivroResponse criado = livroService.criar(request);
		return ResponseEntity.created(URI.create("/api/livros/" + criado.id())).body(criado);
	}

	@PutMapping("/{id}")
	public LivroResponse atualizar(@PathVariable Long id, @Valid @RequestBody LivroRequest request) {
		return livroService.atualizar(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		livroService.apagar(id);
		return ResponseEntity.noContent().build();
	}
}
