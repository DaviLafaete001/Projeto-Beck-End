package com.example.projeto.biblioteca.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "emprestimo")
public class Emprestimo_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_emprestimo", nullable = false)
    private Date dataEmprestimo;

    @Column(name = "data_devolucao")
    private Date dataDevolucao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "leitor_id", nullable = false)
    private Leitor_Entity leitor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro_Entity livro;	
    
    
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    
    
    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }
    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    
    public Date getDataDevolucao() {
        return dataDevolucao;
    }
    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    
    public Leitor_Entity getLeitor() {
        return leitor;
    }
    public void setLeitor(Leitor_Entity leitor) {
        this.leitor = leitor;
    }

    
    public Livro_Entity getLivro() {
        return livro;
    }
    public void setLivro(Livro_Entity livro) {
        this.livro = livro;
    }
	
    
    
    @Override
    public String toString() {
        return "Emprestimo_Entity [id=" + id + ", dataEmprestimo=" + dataEmprestimo +", dataDevolucao=" + dataDevolucao + ", leitor=" + leitor + ", livro=" + livro + "]";
    }
}
