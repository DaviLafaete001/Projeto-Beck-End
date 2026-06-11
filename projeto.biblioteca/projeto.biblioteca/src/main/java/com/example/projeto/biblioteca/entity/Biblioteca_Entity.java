package com.example.projeto.biblioteca.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "biblioteca")
public class Biblioteca_Entity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", length = 100, nullable = false)
    private String nome;
    
    //@Column(name = "cnpj", length = 14, nullable = false)
    @Column(unique = true)
    private String cnpj;

    @Column(name = "endereco")
    private String endereco;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "biblioteca")
    private List<Livro_Entity> livros;

    @OneToMany(mappedBy = "biblioteca")
    private List<Leitor_Entity> leitores;
    
    
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    
    public String getEmailContato() {
        return email;
    }
    public void setEmailContato(String email) {
        this.email = email;
    }

    
    public List<Livro_Entity> getLivros() {
        return livros;
    }
    public void setLivros(List<Livro_Entity> livros_id) {
        this.livros = livros_id;
    }

    
    public List<Leitor_Entity> getLeitores() {
        return leitores;
    }
    public void setLeitores(List<Leitor_Entity> leitores) {
        this.leitores = leitores;
    }
    
    
    
    @Override
    public String toString() {
        return "Biblioteca_Entity [id=" + id + ", nome=" + nome + ",cnpj=" + cnpj + ",endereco=" + endereco + ", telefone=" + telefone + ",email" + email + ", livros=" + livros + ", leitores" + leitores + " ]";
    }
}
