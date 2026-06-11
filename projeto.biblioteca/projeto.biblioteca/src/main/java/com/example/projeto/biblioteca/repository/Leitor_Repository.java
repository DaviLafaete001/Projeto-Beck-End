package com.example.projeto.biblioteca.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.projeto.biblioteca.entity.Leitor_Entity;


@Repository
public interface Leitor_Repository extends JpaRepository <Leitor_Entity, Long> {

	Optional<Leitor_Entity> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

	
}
