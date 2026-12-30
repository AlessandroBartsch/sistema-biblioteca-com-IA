package com.alessandro.sistema_biblioteca_com_ia.shared;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alessandro.sistema_biblioteca_com_ia.livro.IsbnJaCadastradoException;
import com.alessandro.sistema_biblioteca_com_ia.livro.LivroNaoEncontradoException;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(LivroNaoEncontradoException.class)
	public ResponseEntity<Map<String, String>> naoEncontrado(LivroNaoEncontradoException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", ex.getMessage()));
	}

	@ExceptionHandler(IsbnJaCadastradoException.class)
	public ResponseEntity<Map<String, String>> isbnRepetido(IsbnJaCadastradoException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("erro", ex.getMessage()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> validacao(MethodArgumentNotValidException ex) {
		String mensagem = ex.getBindingResult().getFieldErrors().stream()
				.findFirst()
				.map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
				.orElse("dados invalidos");
		return ResponseEntity.badRequest().body(Map.of("erro", mensagem));
	}
}
