package com.Prova.prova.entity;

import jakarta.persistence.*;
import org.hibernate.engine.spi.Status;

@Entity @Table(name= "tbl_produtos") public class Produto {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private Status status_produto;

    public Produto(Long id, String nome, String descricao, Double preco, Status status_produto){

    }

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Status getStatus_produto() {
        return status_produto;
    }

    public void setStatus_produto(Status status_produto) {
        this.status_produto = status_produto;
    }
}