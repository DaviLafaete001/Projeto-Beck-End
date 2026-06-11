package com.example.projeto.biblioteca.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.repository.Biblioteca_Repository;

@Service
public class Biblioteca_Service {

	private final Biblioteca_Repository biblioteca_repository;

	
    public Biblioteca_Service(Biblioteca_Repository biblioteca_repository) {
        
    	this.biblioteca_repository = biblioteca_repository;
    }

    
    public List<Biblioteca_Entity> findAll() {   
    	return biblioteca_repository.findAll();
    }

    
    public Biblioteca_Entity findById(Long id) {
        
    	return biblioteca_repository.findById(id).orElse(null);
    }

    
    public Biblioteca_Entity save(Biblioteca_Entity biblioteca) {

        if (biblioteca_repository.existsByCnpj(biblioteca.getCnpj())) {
            
        	throw new RuntimeException("CNPJ já cadastrado.");
        }

        biblioteca.setId(null);

        return biblioteca_repository.save(biblioteca);
    }
    

    public Biblioteca_Entity update(Biblioteca_Entity biblioteca) {

        Long id = biblioteca.getId();

        if (id != null && biblioteca_repository.existsById(id)) {
            
        	return biblioteca_repository.save(biblioteca);
        }

        return null;
    }

    
    public void deleteById(Long id) {

        if (id != null && biblioteca_repository.existsById(id)) {
            
        	biblioteca_repository.deleteById(id);
        }
    }

    
    public void deleteAll() {
    	
        biblioteca_repository.deleteAllInBatch();
    }
    
}
