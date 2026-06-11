package com.example.projeto.biblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.projeto.biblioteca.entity.Livro_Entity;


@Repository
public interface Livro_Repository extends JpaRepository <Livro_Entity, Long>  {

	List<Livro_Entity> findByTituloContainingIgnoreCase(String titulo);

    List<Livro_Entity> findByAutorContainingIgnoreCase(String autor);

    List<Livro_Entity> findByBibliotecaId(Long bibliotecaId);

}
