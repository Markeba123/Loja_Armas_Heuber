package com.br;

import jakarta.persistence.*;
import java.sql.Timestamp;
import com.fasterxml.jackson.annotation.JsonFormat; // Importação necessária para formatar o JSON

@Entity 
@Table(name="armas_fogo")
public class ArmasFogo {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY) 
    
    private Long id; //Atributo privado de mapeamento da coluna mediante ao ID do produto
    private String modelo; //Atributo privado de mapeamento da coluna mediante ao modelo
    private String calibre; //Atributo privado de mapeamento da coluna mediante ao calibre
    
    @Column(name="preco_venda") //Atributo privado de mapeamento da coluna mediante ao preço de venda
    private double precoVenda;
    
    @Column(name="quantidade_estoque") //Atributo privado de mapeamento da coluna mediante a quantidade em estoque
    private int quantidadeEstoque;
    
    @Column(name="semi_automatica") //Atributo privado de mapeamento da coluna mediante a ser uma arma semi - automática
    private boolean semiAutomatica;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "America/Sao_Paulo")
    @Column(name="data_entrada") //Atributo privado de mapeamento da coluna mediante a data e horário de cadastro do produto
    private Timestamp dataEntrada;

    //Construtor padrão essencial para criar instâncias da classe ao buscar dados
    public ArmasFogo() {
        super();
    }

    //Construtor com argumentos facilita a criação de objetos já preenchidos no código Java
    public ArmasFogo(Long id, String modelo, String calibre, double precoVenda, 
                     int quantidadeEstoque, boolean semiAutomatica, Timestamp dataEntrada) {
        super();
        this.id = id;
        this.modelo = modelo;
        this.calibre = calibre;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
        this.semiAutomatica = semiAutomatica;
        this.dataEntrada = dataEntrada;
    }

    public Long getId() { return id; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao ID
    public void setId(Long id) { this.id = id; }
    
    public String getModelo() { return modelo; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao modelo da arma
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCalibre() { return calibre; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao calibre da arma
    public void setCalibre(String calibre) { this.calibre = calibre; }

    public double getPrecoVenda() { return precoVenda; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao preço de venda de um produto
    public void setPrecoVenda(double precoVenda) { this.precoVenda = precoVenda; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes a quantidade em estoque de um produto
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    public boolean isSemiAutomatica() { return semiAutomatica; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao produto que apresenta (ou não) a característica semi - automática
    public void setSemiAutomatica(boolean semiAutomatica) { this.semiAutomatica = semiAutomatica; }

    public Timestamp getDataEntrada() { return dataEntrada; } //Permitem a leitura e gravação segura dos dados nos atributos privados referentes ao horário de cadastro do produto
    public void setDataEntrada(Timestamp dataEntrada) { this.dataEntrada = dataEntrada; }
}