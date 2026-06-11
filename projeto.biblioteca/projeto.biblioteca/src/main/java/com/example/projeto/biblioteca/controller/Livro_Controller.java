package com.example.projeto.biblioteca.controller;

import java.util.List;
//import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projeto.biblioteca.entity.Livro_Entity;
//import com.example.projeto.biblioteca.repository.Livro_Repository;
//import com.example.projeto.biblioteca.service.Biblioteca_Service;
import com.example.projeto.biblioteca.service.Livro_Service;

@RestController
@RequestMapping("/api/livros")
public class Livro_Controller {

    private final Livro_Service livro_service;

    public Livro_Controller(Livro_Service livro_service) {
        this.livro_service = livro_service;
    }

    @GetMapping
    public ResponseEntity<List<Livro_Entity>> findAll() {
        return ResponseEntity.ok(livro_service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro_Entity> findById(@PathVariable Long id) {

        Livro_Entity livro = livro_service.findById(id);

        if (livro == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(livro);
    }

    @PostMapping
    public ResponseEntity<Livro_Entity> save(
            @RequestBody Livro_Entity livro) {

        Livro_Entity novoLivro =
                livro_service.save(livro);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoLivro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro_Entity> update(
            @PathVariable Long id,
            @RequestBody Livro_Entity livro) {

        livro.setId(id);

        Livro_Entity livroAtualizado =
                livro_service.update(livro);

        if (livroAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(livroAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        livro_service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
}
