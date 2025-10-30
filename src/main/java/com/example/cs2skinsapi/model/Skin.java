package com.example.cs2skinsapi.model;

public class Skin {
    private Long id;
    private String nome;
    private String raridade;
    private double preco;

    public Skin() {}

    public Skin(Long id, String nome, String raridade, double preco) {
        this.id = id;
        this.nome = nome;
        this.raridade = raridade;
        this.preco = preco;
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

    public String getRaridade() {
        return raridade;
    }

    public void setRaridade(String raridade) {
        this.raridade = raridade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}