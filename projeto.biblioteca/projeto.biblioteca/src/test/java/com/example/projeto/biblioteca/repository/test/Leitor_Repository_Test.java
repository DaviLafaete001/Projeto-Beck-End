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

import com.example.projeto.biblioteca.entity.Leitor_Entity;
import com.example.projeto.biblioteca.repository.Leitor_Repository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
@TestPropertySource(locations = "classpath:application.properties")
public class Leitor_Repository_Test {

    @Autowired
    Leitor_Repository leitor_repository;

    @Test
    public void findAll() {

        // Act
        List<Leitor_Entity> leitores = leitor_repository.findAll();

        // Assert
        assertNotNull(leitores);

        // Print
        leitores.forEach(System.out::println);
    }
    
}
