package com.sgp.testes; // Declaração do pacote

import com.sgp.modelos.Passaro;

public class Teste { // Definição da classe Teste

    public static void main(String[] args) {
        // Testando o método com uma pessoa não inicializada
        Passaro passaroNula = null;
        imprimirPassaro(passaroNula);

        // Testando o método com uma pessoa inicializada
        Passaro passaro = new Passaro("Falcão", 20);
        imprimirPassaro(passaro);

        // Testando o construtor com valores padrão
        Passaro passaroPadrao = new Passaro();
        System.out.println("\nTestando construtor com valores padrão:");
        imprimirPassaro(passaroPadrao);

        // Acesso ao método público
        passaro.saudacao();

        // Acessando o atributo através do getter público
        System.out.println("Especie (público): " + passaro.getEspecie());

        // Modificando o atributo privado através do setter
        pessoa.setEspecie("arara");
        System.out.println("Especie modificado (setter): " + passaro.getEspecie());

        // Modificando a idade através do setter
        pessoa.setCor("azul");
        System.out.println("Passaro após modificações: " + passaro.toString());
    }

    // Método estático para imprimir informações de uma pessoa
    public static void imprimirPassaro(Passaro passaro) {
        if (passaro == null) {
            System.out.println("Passaro não inicializada!");
            return;
        }
        System.out.println(passaro);
        passaro.countruirninho();
    }
}
