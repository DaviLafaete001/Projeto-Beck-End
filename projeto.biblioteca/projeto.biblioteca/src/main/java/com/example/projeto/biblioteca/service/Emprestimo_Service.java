package com.example.projeto.biblioteca.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.projeto.biblioteca.entity.Emprestimo_Entity;
import com.example.projeto.biblioteca.entity.Leitor_Entity;
import com.example.projeto.biblioteca.entity.Livro_Entity;
import com.example.projeto.biblioteca.repository.Emprestimo_Repository;
import com.example.projeto.biblioteca.repository.Leitor_Repository;
import com.example.projeto.biblioteca.repository.Livro_Repository;

@Service
public class Emprestimo_Service {

	private final Emprestimo_Repository emprestimo_repository;
    private final Livro_Repository livro_repository;
    private final Leitor_Repository leitor_repository;

    public Emprestimo_Service(
            Emprestimo_Repository emprestimo_repository,
            Livro_Repository livro_repository,
            Leitor_Repository leitor_repository) {

        this.emprestimo_repository = emprestimo_repository;
        this.livro_repository = livro_repository;
        this.leitor_repository = leitor_repository;
    }


    
    public List<Emprestimo_Entity> findAll() {
        
    	return emprestimo_repository.findAll();
    }

    
    public Emprestimo_Entity findById(Long id) {
        
    	return emprestimo_repository.findById(id).orElse(null);
    }

    
    public Emprestimo_Entity save(
            Emprestimo_Entity emprestimo) {

        Long livroId =
                emprestimo.getLivro().getId();

        Long leitorId =
                emprestimo.getLeitor().getId();

        Livro_Entity livro =
                livro_repository.findById(livroId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Livro não encontrado"));

        Leitor_Entity leitor =
                leitor_repository.findById(leitorId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Leitor não encontrado"));

        if (livro.getQuantidadeDisponivel() <= 0) {

            throw new RuntimeException(
                    "Livro sem estoque");
        }

        livro.setQuantidadeDisponivel(
                livro.getQuantidadeDisponivel() - 1);

        livro_repository.save(livro);

        emprestimo.setLivro(livro);
        emprestimo.setLeitor(leitor);

        return emprestimo_repository.save(emprestimo);
    }

    
    public Emprestimo_Entity update(Emprestimo_Entity emprestimo) {

        Long id = emprestimo.getId();

        if (id != null && emprestimo_repository.existsById(id)) {
            
        	return emprestimo_repository.save(emprestimo);
        }

        return null;
    }

    
    public Emprestimo_Entity devolverLivro(Long emprestimoId) {

        Emprestimo_Entity emprestimo =
                emprestimo_repository.findById(emprestimoId)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Empréstimo não encontrado"));

        Livro_Entity livro = emprestimo.getLivro();

        livro.setQuantidadeDisponivel(
                livro.getQuantidadeDisponivel() + 1);

        livro_repository.save(livro);

        emprestimo.setDataDevolucao(new java.sql.Date(System.currentTimeMillis()));

        return emprestimo_repository.save(emprestimo);
    }


    
    public void deleteById(Long id) {

        if (id != null && emprestimo_repository.existsById(id)) {
            
        	emprestimo_repository.deleteById(id);
        }
    }

    public void deleteAll() {
        
    	emprestimo_repository.deleteAllInBatch();
    }
    
    
    
}
