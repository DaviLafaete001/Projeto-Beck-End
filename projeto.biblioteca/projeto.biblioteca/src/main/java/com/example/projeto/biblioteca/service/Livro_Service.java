package com.example.projeto.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.entity.Livro_Entity;
import com.example.projeto.biblioteca.repository.Biblioteca_Repository;
import com.example.projeto.biblioteca.repository.Livro_Repository;

@Service
public class Livro_Service {

	private final Livro_Repository livro_repository;
    private final Biblioteca_Repository biblioteca_repository;

    public Livro_Service(
            Livro_Repository livro_repository,
            Biblioteca_Repository biblioteca_repository) {

        this.livro_repository = livro_repository;
        this.biblioteca_repository = biblioteca_repository;
    }


    
    public List<Livro_Entity> findAll() {
        
    	return livro_repository.findAll();
    }

    
    public Livro_Entity findById(Long id) {
       
    	return livro_repository.findById(id).orElse(null);
    }

    
    public Livro_Entity save(Livro_Entity livro) {

        Long bibliotecaId =
                livro.getBiblioteca().getId();

        Biblioteca_Entity biblioteca =
                biblioteca_repository.findById(bibliotecaId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Biblioteca não encontrada"));

        livro.setBiblioteca(biblioteca);

        return livro_repository.save(livro);
    }



    
    
    public Livro_Entity update(Livro_Entity livro) {

        Long id = livro.getId();

        if (id != null && livro_repository.existsById(id)) {
            
        	return livro_repository.save(livro);
        }

        return null;
    }

    
    public void deleteById(Long id) {

        if (id != null && livro_repository.existsById(id)) {
            
        	livro_repository.deleteById(id);
        }
    }

    
    public void deleteAll() {
        
    	livro_repository.deleteAllInBatch();
    }
    
}
