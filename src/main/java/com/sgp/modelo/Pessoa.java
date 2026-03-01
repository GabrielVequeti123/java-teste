package com.sgp.modelo;

public class Pessoa {

    //caracteristica / Tipo / Apelido
    private String nome; //Atributo privado de tipo String (nome)
    private int idade; //Atributo privado de tipo int (nome)

    //Construtor
    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    //Construtor padrão
        public Pessoa(){
            this.nome = "Davi";
            this.idade = 16;
        }

    //Saudação 
    public void saudacao(){
        if (!temMateriais) {
            System.out.println(especie + " precisa coletar gravetos e folhas primeiro.");
            coletarMateriais();
        }
    }

    //Métodos Getters e Setters para controle de acesso dos atributos privados
    public String getNome(){
        return nome;
    }
}