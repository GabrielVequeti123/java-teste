package com.sgp.modelo;

public class Carro {

    private String modelo;
    private String cor;

    public Carro(String modelo, String cor) {
        this.modelo = modelo;
        this.cor = cor;
    }

    public Carro() {
        this.modelo = "Fusca";
        this.cor = "Branco";
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
    }

    public String getModelo() {
        return modelo;
    }
}