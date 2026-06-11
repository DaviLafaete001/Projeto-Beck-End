package com.example.projeto.biblioteca.service.test;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;
import com.example.projeto.biblioteca.service.Biblioteca_Service;

@SpringBootTest
@Transactional
@Rollback(false)
@TestPropertySource(locations = "classpath:application.properties")
public class Biblioteca_Service_Test {

    @Autowired
    Biblioteca_Service biblioteca_service;

    @Test
    public void findAll() {

        List<Biblioteca_Entity> bibliotecas = biblioteca_service.findAll();

        System.out.println(bibliotecas);
    }

    
    @Test
    public void findById() {

        Long id = 1L;

        Biblioteca_Entity biblioteca = biblioteca_service.findById(id);

        System.out.println(biblioteca);
    }

    
    @Test
    public void save() {

        Biblioteca_Entity biblioteca = new Biblioteca_Entity();
        
        biblioteca.setNome("Biblioteca Central");
        biblioteca.setCnpj("12345678901234");
        biblioteca.setEndereco("Rua A");
        biblioteca.setTelefone("81999999999");
        biblioteca.setEmailContato("biblioteca@email.com");

        biblioteca = biblioteca_service.save(biblioteca);

        System.out.println(biblioteca);
    }

    //@Test
    public void update() {

        Biblioteca_Entity biblioteca = biblioteca_service.findById(1L);

        biblioteca.setNome("Biblioteca Atualizada");

        biblioteca = biblioteca_service.update(biblioteca);

        System.out.println(biblioteca);
    }

    
   // @Test
    public void deleteById() {

        Long id = 1L;

        biblioteca_service.deleteById(id);
    }

    
   // @Test
    public void deleteAll() {

        biblioteca_service.deleteAll();
    }

}
