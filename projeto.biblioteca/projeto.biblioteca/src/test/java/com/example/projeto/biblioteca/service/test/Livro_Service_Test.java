package com.example.projeto.biblioteca.service.test;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.entity.Livro_Entity;
import com.example.projeto.biblioteca.service.Livro_Service;


@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class Livro_Service_Test {

    @Autowired
    Livro_Service livro_service;

    @Test
    public void findAll() {

        List<Livro_Entity> livros = livro_service.findAll();

        System.out.println(livros);
    }

    
    @Test
    public void findById() {

        Livro_Entity livro = livro_service.findById(1L);

        System.out.println(livro);
    }

    
    @Test
    public void save() {

        Biblioteca_Entity biblioteca = new Biblioteca_Entity();

        biblioteca.setId(1L);

        Livro_Entity livro = new Livro_Entity();

        livro.setTitulo("Java Spring Boot 2");
        livro.setAutor("Autor Teste 2");
        livro.setAnoPublicacao(2025);
        livro.setEditora("Editora Teste 2");
        livro.setNumeroPaginas(350);
        livro.setQuantidadeDisponivel(10);
        livro.setBiblioteca(biblioteca);

        livro = livro_service.save(livro);

        System.out.println(livro);
    }

    
    //@Test
    public void update() {

        Livro_Entity livro = livro_service.findById(1L);

        livro.setTitulo("Livro Atualizado");

        livro = livro_service.update(livro);

        System.out.println(livro);
    }
    

    //@Test
    public void deleteById() {

        livro_service.deleteById(1L);
    }

    
   // @Test
    public void deleteAll() {

        livro_service.deleteAll();
    }
	
}
