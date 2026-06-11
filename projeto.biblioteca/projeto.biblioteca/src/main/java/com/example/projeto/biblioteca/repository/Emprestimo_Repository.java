package com.example.projeto.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.projeto.biblioteca.entity.Emprestimo_Entity;


@Repository
public interface Emprestimo_Repository extends JpaRepository<Emprestimo_Entity, Long> {

	List<Emprestimo_Entity> findByLeitorId(Long leitorId);

    List<Emprestimo_Entity> findByLivroId(Long livroId);
}
