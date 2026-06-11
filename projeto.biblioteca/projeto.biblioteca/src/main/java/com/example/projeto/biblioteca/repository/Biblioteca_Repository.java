package com.example.projeto.biblioteca.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.projeto.biblioteca.entity.Biblioteca_Entity;


@Repository
public interface Biblioteca_Repository extends JpaRepository <Biblioteca_Entity, Long> {
	
    Optional<Biblioteca_Entity> findByCnpj(String cnpj);

    boolean existsByCnpj(String cnpj);

}
