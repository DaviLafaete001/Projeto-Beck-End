package com.example.projeto.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.entity.Leitor_Entity;
import com.example.projeto.biblioteca.repository.Biblioteca_Repository;
import com.example.projeto.biblioteca.repository.Leitor_Repository;

@Service
public class Leitor_Service {

    private final Leitor_Repository leitor_repository;
    private final Biblioteca_Repository biblioteca_repository;

    public Leitor_Service(
            Leitor_Repository leitor_repository,
            Biblioteca_Repository biblioteca_repository) {

        this.leitor_repository = leitor_repository;
        this.biblioteca_repository = biblioteca_repository;
    }

    
    public List<Leitor_Entity> findAll() {
        
    	return leitor_repository.findAll();
    }

    
    public Leitor_Entity findById(Long id) {
        
    	return leitor_repository.findById(id).orElse(null);
    }

    
    public Leitor_Entity save(Leitor_Entity leitor) {

        if (leitor_repository.existsByCpf(leitor.getCpf())) {
            throw new RuntimeException("CPF já cadastrado");
        }

        Long bibliotecaId =
                leitor.getBiblioteca().getId();

        Biblioteca_Entity biblioteca =
                biblioteca_repository.findById(bibliotecaId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Biblioteca não encontrada"));

        leitor.setBiblioteca(biblioteca);

        return leitor_repository.save(leitor);
    }

    
    
    public Leitor_Entity update(Leitor_Entity leitor) {

        Long id = leitor.getId();

        if (id != null && leitor_repository.existsById(id)) {
            
        	return leitor_repository.save(leitor);
        }

        return null;
    }

    
    public void deleteById(Long id) {

        if (id != null && leitor_repository.existsById(id)) {
            
        	leitor_repository.deleteById(id);
        }
    }

    
    public void deleteAll() {
        
    	leitor_repository.deleteAllInBatch();
    }
}
