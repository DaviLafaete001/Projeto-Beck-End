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

import com.example.projeto.biblioteca.entity.Leitor_Entity;
//import com.example.projeto.biblioteca.repository.Leitor_Repository;
import com.example.projeto.biblioteca.service.Leitor_Service;
//import com.example.projeto.biblioteca.service.Livro_Service;

@RestController
@RequestMapping("/api/leitores")
public class Leitor_Controller {

    private final Leitor_Service leitor_service;

    public Leitor_Controller(Leitor_Service leitor_service) {
        this.leitor_service = leitor_service;
    }

    @GetMapping
    public ResponseEntity<List<Leitor_Entity>> findAll() {
        return ResponseEntity.ok(leitor_service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leitor_Entity> findById(@PathVariable Long id) {

        Leitor_Entity leitor = leitor_service.findById(id);

        if (leitor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(leitor);
    }

    @PostMapping
    public ResponseEntity<Leitor_Entity> save(
            @RequestBody Leitor_Entity leitor) {

        Leitor_Entity novoLeitor =
                leitor_service.save(leitor);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoLeitor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Leitor_Entity> update(
            @PathVariable Long id,
            @RequestBody Leitor_Entity leitor) {

        leitor.setId(id);

        Leitor_Entity leitorAtualizado =
                leitor_service.update(leitor);

        if (leitorAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(leitorAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        leitor_service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
}
