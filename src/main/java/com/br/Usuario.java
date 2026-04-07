package com.br;

import jakarta.persistence.*;
import java.sql.Timestamp;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name="usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id; //Atributo privado de mapeamento da coluna mediante ao ID do usuário

    private String nome; //Atributo privado de mapeamento da coluna mediante ao nome do usuário
    
    @Column(unique = true, nullable = false) //Segurança (email único)
    private String email; //Atributo privado de mapeamento da coluna mediante ao email
    
    private String senha; //Atributo privado de mapeamento da coluna mediante a senha do usuário

    @Column(unique = true, nullable = false, length = 14) //Segurança (CPF único)
    private String cpf; //Atributo privado de mapeamento da coluna mediante ao CPF do usuário

    private boolean administrador; //Atributo privado de mapeamento da coluna mediante a característica de um usuário ser administrador

    private int idade; //Atributo privado de mapeamento da coluna mediante a idade do usuário

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "America/Sao_Paulo")
    @Column(name="data_cadastro")//Atributo privado de mapeamento da coluna mediante a data de cadastro do usuário
    private Timestamp dataCadastro;

    //Construtor padrão essencial para criar instâncias da classe ao buscar dados
    public Usuario() {
        super();
    }

    //Construtor com argumentos facilita a criação de objetos já preenchidos no código Java
    public Usuario(Long id, String nome, String email, String senha, String cpf, boolean administrador, int idade, Timestamp dataCadastro) {
        super();
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cpf = cpf;
        this.administrador = administrador;
        this.idade = idade;
        this.dataCadastro = dataCadastro;
    }

    public Long getId() { return id; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao ID
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao nome do usuário
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao email do usuário
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a senha do usuário
    public void setSenha(String senha) { this.senha = senha; }

    public String getCpf() { return cpf; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao CPF do usuário
    public void setCpf(String cpf) { this.cpf = cpf; }

    public boolean isAdministrador() { return administrador; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a ser ou não um administrador
    public void setAdministrador(boolean administrador) { this.administrador = administrador; }

    public int getIdade() { return idade; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a idade do usuário
    public void setIdade(int idade) { this.idade = idade; }

    public Timestamp getDataCadastro() { return dataCadastro; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a data de cadastro do usuário
    public void setDataCadastro(Timestamp dataCadastro) { this.dataCadastro = dataCadastro; }
}
