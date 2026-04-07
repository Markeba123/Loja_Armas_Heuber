package com.br;

import jakarta.persistence.*;
import java.sql.Timestamp; 
import com.fasterxml.jackson.annotation.JsonFormat; //Import importante para o ajuste do horário em BRT no JSON

@Entity
@Table(name="armas_brancas")
public class ArmasBranca {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id; //Atributo privado de mapeamento da coluna mediante ao ID do produto
    
    private String tipo; //Atributo privado de mapeamento da coluna mediante ao modelo de arma          
    
    @Column(name="material_lamina") //Atributo privado de mapeamento da coluna mediante ao material da lâmina
    private String materialLamina;
    
    @Column(name="preco_venda") //Atributo privado de mapeamento da coluna mediante ao valor de comercialização do produto
    private double precoVenda; 

    @Column(name="quantidade_estoque") //Atributo privado de mapeamento da coluna mediante ao controle de inventário disponível
    private int quantidadeEstoque;          

    @Column(name="possui_bainha") //Atributo privado de mapeamento da coluna mediante a característica de possuir ou não uma bainha
    private boolean possuiBainha;   

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "America/Sao_Paulo")
    @Column(name="data_entrada") //Atributo privado de mapeamento da coluna mediante a data de cadastro de um produto
    private Timestamp dataEntrada;

    //Construtor padrão essencial para criar instâncias da classe ao buscar dados
    public ArmasBranca() {
        super();
    }

    //Construtor com argumentos facilita a criação de objetos já preenchidos no código Java
    public ArmasBranca(Long id, String tipo, String materialLamina, double precoVenda, 
                       int quantidadeEstoque, boolean possuiBainha, Timestamp dataEntrada) {
        super();
        this.id = id;
        this.tipo = tipo;
        this.materialLamina = materialLamina;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
        this.possuiBainha = possuiBainha;
        this.dataEntrada = dataEntrada;
    }

    public Long getId() { return id; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao ID
    public void setId(Long id) { this.id = id; }

    public String getTipo() { return tipo; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao tipo (modelo) de arma
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMaterialLamina() { return materialLamina; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao material da lâmina
    public void setMaterialLamina(String materialLamina) { this.materialLamina = materialLamina; }

    public double getPrecoVenda() { return precoVenda; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao preço de venda
    public void setPrecoVenda(double precoVenda) { this.precoVenda = precoVenda; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes à quantidade em estoque
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    public boolean isPossuiBainha() { return possuiBainha; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a característica de possuir ou não uma bainha
    public void setPossuiBainha(boolean possuiBainha) { this.possuiBainha = possuiBainha; }

    public Timestamp getDataEntrada() { return dataEntrada; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a data de cadastro de um produto 
    public void setDataEntrada(Timestamp dataEntrada) { this.dataEntrada = dataEntrada; }
}