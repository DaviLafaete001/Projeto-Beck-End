package com.example.projeto.biblioteca.entity;

import java.sql.Date;
import java.util.List;

//import jakarta.persistence.*;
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
@Table(name = "leitor")
public class Leitor_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_completo", nullable = false)
    private String nomeCompleto;

    //@Column(name = "cpf", length = 11, nullable = false)
    @Column(unique = true)
    private String cpf;

    @Column(name = "email")
    private String email;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "data_nascimento")
    private Date dataNascimento;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "biblioteca_id", nullable = false)
    private Biblioteca_Entity biblioteca;
    
    @OneToMany(mappedBy = "leitor")
    private List<Emprestimo_Entity> emprestimos;
    
	
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    
    public String getNomeCompleto() {
        return nomeCompleto;
    }
    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    
    public Date getDataNascimento() {
        return dataNascimento;
    }
    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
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
        return "Leitor_Entity [id=" + id + ", nomeCompleto=" + nomeCompleto + ",cpf =" +  cpf +", email=" + email + ", telefone=" + telefone + ", endereco=" + endereco + ", dataNascimento=" + dataNascimento + ", biblioteca" + biblioteca + ", emprestimo=" + emprestimos + "]";
    }
}
