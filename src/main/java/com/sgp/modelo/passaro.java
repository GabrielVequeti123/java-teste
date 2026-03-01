package com.sgp.modelo;

public class Passaro {

    public String Especie;
    public String cor;

     //Construtor
    public Passaro(String especie, String cor int tamanho) {
        this.especie = especie;
        this.cor = cor;
    }

    //Construtor padrão
    public Passaro() {
        this.especie = "arara";
        this.cor = "azul";
    }


    public void countruirninho(){
        if (!temMateriais) {
            System.out.println(especie + " precisa coletar gravetos e folhas primeiro.");
            coletarMateriais();
        }
    }

    public void exibirInformacoes() {
        System.out.println("Especie: " + especie);
        System.out.println("Cor: " + cor);
    }

    public String getEspecie() {
        return especie;
    }
     public String getCor() {
        return cor;
    }

    // Defina uma nova especie para o passaro
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    // Defina uma nova cor para o passaro
    public void setCor(int cor) {
        this.cor = cor;
    }


    // Sobrescrita do método toString para uma representação textual do objeto
    @Override
    public String toString() {
    return "Passaro [especie=" + especie + ", cor=" + cor + "]";

}

}