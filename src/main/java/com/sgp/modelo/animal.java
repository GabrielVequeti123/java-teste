package com.sgp.modelo;

public class Animal {

    private String especie;

    public Animal(String especie) {
        this.especie = especie;
    }

    public Animal() {
        this.especie = "Cachorro";
    }

    public void emitirSom() {
        System.out.println("O " + especie + " está fazendo um som.");
    }

    public String getEspecie() {
        return especie;
    }
}