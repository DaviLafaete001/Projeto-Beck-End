package com.example.projeto.biblioteca.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "livro")
public class Livro_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "autor", nullable = false)
    private String autor;

    @Column(name = "ano_publicacao")
    private Integer anoPublicacao;

    @Column(name = "editora")
    private String editora;

    @Column(name = "numero_paginas")
    private Integer numeroPaginas;

    // @Column(name = "quantidade_disponivel")
    @Column(nullable = false)
    private Integer quantidadeDisponivel;

    @ManyToOne(optional = false)
    @JoinColumn(name = "biblioteca_id", nullable = false)
    private Biblioteca_Entity biblioteca;

    @OneToMany(mappedBy = "livro")
    private List<Emprestimo_Entity> emprestimos;
    
    
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    
    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }
    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    
    public String getEditora() {
        return editora;
    }
    public void setEditora(String editora) {
        this.editora = editora;
    }

    
    public Integer getNumeroPaginas() {
        return numeroPaginas;
    }
    public void setNumeroPaginas(Integer numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    
    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }
    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    
    public Biblioteca_Entity getBiblioteca() {
        return biblioteca;
    }
    public void setBiblioteca(Biblioteca_Entity biblioteca) {
        this.biblioteca = biblioteca;
    }

    
    public List<Emprestimo_Entity> getEmprestimos() {
        return emprestimos;
    }
    public void setEmprestimos(List<Emprestimo_Entity> emprestimos) {
        this.emprestimos = emprestimos;
    }

    
    
    
    @Override
    public String toString() {
        return "Livro_Entity [id="+ id +", titulo='" + titulo +", autor=" + autor +", anoPublicacao="+ anoPublicacao +", editora="+ editora +", numeroPaginas=" + numeroPaginas +", quantidadeDisponivel="+ quantidadeDisponivel +", biblioteca_id="+ biblioteca +", emprestimos="+ emprestimos +"]";
    }
    
}
