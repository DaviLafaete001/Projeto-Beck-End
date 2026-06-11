package com.example.projeto.biblioteca.repository.test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.TestPropertySource;

import com.example.projeto.biblioteca.entity.Livro_Entity;
import com.example.projeto.biblioteca.repository.Livro_Repository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
@TestPropertySource(locations = "classpath:application.properties")
public class Livro_Repository_Test {

    @Autowired
    Livro_Repository livro_repository;

    @Test
    public void findAll() {

        // Act
        List<Livro_Entity> livros = livro_repository.findAll();

        // Assert
        assertNotNull(livros);

        // Print
        livros.forEach(System.out::println);
    }
}
