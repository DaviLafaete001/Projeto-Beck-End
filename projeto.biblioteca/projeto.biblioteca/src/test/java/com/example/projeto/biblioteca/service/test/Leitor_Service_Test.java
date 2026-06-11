package com.example.projeto.biblioteca.service.test;

import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.entity.Leitor_Entity;
import com.example.projeto.biblioteca.service.Leitor_Service;


@SpringBootTest
@TestPropertySource(locations = "classpath:application.properties")
public class Leitor_Service_Test {

    @Autowired
    Leitor_Service leitor_service;

    @Test
    public void findAll() {

        List<Leitor_Entity> leitores = leitor_service.findAll();

        System.out.println(leitores);
    }

    
    @Test
    public void findById() {

        Leitor_Entity leitor = leitor_service.findById(1L);

        System.out.println(leitor);
    }

    
    @Test
    public void save() {

        Biblioteca_Entity biblioteca = new Biblioteca_Entity();

        biblioteca.setId(1L);

        Leitor_Entity leitor = new Leitor_Entity();

        leitor.setNomeCompleto("foão Silva");
        leitor.setCpf("32345678900");
        leitor.setEmail("goao@email.com");
        leitor.setTelefone("81999999997");
        leitor.setEndereco("Rua c");
        leitor.setDataNascimento(Date.valueOf("2000-02-06"
        		+ ""));
        leitor.setBiblioteca(biblioteca);

        leitor = leitor_service.save(leitor);

        System.out.println(leitor);
    }

    //@Test
    public void update() {

        Leitor_Entity leitor = leitor_service.findById(1L);

        leitor.setNomeCompleto("Leitor Atualizado");

        leitor = leitor_service.update(leitor);

        System.out.println(leitor);
    }

    
    //@Test
    public void deleteById() {

        leitor_service.deleteById(1L);
    }

    
    //@Test
    public void deleteAll() {

        leitor_service.deleteAll();
    }
    
}
