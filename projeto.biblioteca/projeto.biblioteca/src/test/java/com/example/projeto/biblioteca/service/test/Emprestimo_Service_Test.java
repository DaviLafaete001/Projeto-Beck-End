package com.example.projeto.biblioteca.service.test;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.example.projeto.biblioteca.entity.Emprestimo_Entity;
import com.example.projeto.biblioteca.entity.Leitor_Entity;
import com.example.projeto.biblioteca.entity.Livro_Entity;
import com.example.projeto.biblioteca.service.Emprestimo_Service;


@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class Emprestimo_Service_Test {
	
    @Autowired
    Emprestimo_Service emprestimo_service;

    @Test
    public void findAll() {

        List<Emprestimo_Entity> emprestimos = emprestimo_service.findAll();

        System.out.println(emprestimos);
    }
    

    @Test
    public void findById() {

        Emprestimo_Entity emprestimo = emprestimo_service.findById(1L);

        System.out.println(emprestimo);
    }

    
    @Test
    public void save() {

        Leitor_Entity leitor = new Leitor_Entity();

        leitor.setId(1L);

        Livro_Entity livro = new Livro_Entity();

        livro.setId(1L);

        Emprestimo_Entity emprestimo = new Emprestimo_Entity();
        
        emprestimo.setDataEmprestimo(Date.valueOf("2026-06-05"));
        
        emprestimo.setDataDevolucao(Date.valueOf("2026-07-05"));

        emprestimo.setLeitor(leitor);
        
        emprestimo.setLivro(livro);

        emprestimo = emprestimo_service.save(emprestimo);

        System.out.println(emprestimo);
    }
    

    
   // @Test
    public void update() {

        Emprestimo_Entity emprestimo = emprestimo_service.findById(1L);

        emprestimo.setDataDevolucao(Date.valueOf("2026-06-10"));

        emprestimo = emprestimo_service.update(emprestimo);

        System.out.println(emprestimo);
    }

    
    
    @Test
    public void devolverLivro() {

        Emprestimo_Entity emprestimo =
                emprestimo_service.devolverLivro(1L);

        System.out.println(emprestimo);
    }

    
    //@Test
    public void deleteById() {

        emprestimo_service.deleteById(1L);
    }

    
    //@Test
    public void deleteAll() {

        emprestimo_service.deleteAll();
    }

}
