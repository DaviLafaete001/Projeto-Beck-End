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

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
//import com.example.projeto.biblioteca.repository.Biblioteca_Repository;
import com.example.projeto.biblioteca.service.Biblioteca_Service;

@RestController
@RequestMapping("/api/bibliotecas")
public class Biblioteca_Controller {

	private final Biblioteca_Service biblioteca_service;

    public Biblioteca_Controller(Biblioteca_Service biblioteca_service) {
        this.biblioteca_service = biblioteca_service;
    }

    @GetMapping
    public ResponseEntity<List<Biblioteca_Entity>> findAll() {
        return ResponseEntity.ok(biblioteca_service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Biblioteca_Entity> findById(@PathVariable Long id) {

        Biblioteca_Entity biblioteca =
                biblioteca_service.findById(id);

        if (biblioteca == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(biblioteca);
    }

    @PostMapping
    public ResponseEntity<Biblioteca_Entity> save(
            @RequestBody Biblioteca_Entity biblioteca) {

        Biblioteca_Entity novaBiblioteca = biblioteca_service.save(biblioteca);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaBiblioteca);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Biblioteca_Entity> update(
            @PathVariable Long id,
            @RequestBody Biblioteca_Entity biblioteca) {

        biblioteca.setId(id);

        Biblioteca_Entity bibliotecaAtualizada =
                biblioteca_service.update(biblioteca);

        if (bibliotecaAtualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(bibliotecaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        biblioteca_service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
}
