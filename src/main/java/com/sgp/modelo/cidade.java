package com.sgp.modelo;

public class Cidade {

    private String nome;

    public Cidade(String nome) {
        this.nome = nome;
    }

    public Cidade() {
        this.nome = "São Paulo";
    }

    public void mostrarCidade() {
        System.out.println("Cidade: " + nome);
    }

    public String getNome() {
        return nome;
    }
}