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

import com.example.projeto.biblioteca.entity.Emprestimo_Entity;
//import com.example.projeto.biblioteca.repository.Emprestimo_Repository;
import com.example.projeto.biblioteca.service.Emprestimo_Service;

@RestController
@RequestMapping("/api/emprestimos")
public class Emprestimo_Controller {

	private final Emprestimo_Service emprestimo_service;

    public Emprestimo_Controller(
            Emprestimo_Service emprestimo_service) {

        this.emprestimo_service = emprestimo_service;
    }

    @GetMapping
    public ResponseEntity<List<Emprestimo_Entity>> findAll() {

        return ResponseEntity.ok(
                emprestimo_service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Emprestimo_Entity> findById(
            @PathVariable Long id) {

        Emprestimo_Entity emprestimo =
                emprestimo_service.findById(id);

        if (emprestimo == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(emprestimo);
    }

    @PostMapping
    public ResponseEntity<Emprestimo_Entity> save(
            @RequestBody Emprestimo_Entity emprestimo) {

        Emprestimo_Entity novoEmprestimo =
                emprestimo_service.save(emprestimo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoEmprestimo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Emprestimo_Entity> update(
            @PathVariable Long id,
            @RequestBody Emprestimo_Entity emprestimo) {

        emprestimo.setId(id);

        Emprestimo_Entity emprestimoAtualizado =
                emprestimo_service.update(emprestimo);

        if (emprestimoAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(emprestimoAtualizado);
    }

    @PutMapping("/devolver/{id}")
    public ResponseEntity<Emprestimo_Entity> devolverLivro(
            @PathVariable Long id) {

        Emprestimo_Entity emprestimo =
                emprestimo_service.devolverLivro(id);

        return ResponseEntity.ok(emprestimo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        emprestimo_service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
}
