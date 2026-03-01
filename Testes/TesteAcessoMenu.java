package com.sgp.testes;

import java.util.Scanner;

import com.sgp.modelos.Passaro;
import com.sgp.util.Validacoes;

public class TesteAcessoMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Passaro passaro = new Passaro("Teste", 20);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(passaro.toString());
                    break;
                case 2:
                    alterarEspecie(passaro, scanner);
                    break;
                case 3:
                    alterarCor(passaro, scanner);
                    break;
                case 4:
                    pessoa.countruirninho();
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar dados do passaro");
        System.out.println("2. Alterar especie");
        System.out.println("3. Alterar cor");
        System.out.println("4. Mostrar countruirninho");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarEspecie(Passaro passaro, Scanner scanner) {
        System.out.print("Digite uma nova especie: ");
        String novoEspecie = scanner.nextLine();
        if (Validacoes.especieValido(novoEspecie)) {
            pessoa.setEspecie(novoEspecie);
            System.out.println("Especie alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroEspecie(novoEspecie));
        }
    }

    public static void alterarCor(Passaro passaro, Scanner scanner) {
        System.out.print("Digite a nova cor: ");
        try {
            int novaCor = Integer.parseInt(scanner.nextLine());
            if (Validacoes.corValida(novacor)) {
                pessoa.setCor(novaCor);
                System.out.println("Cor alterada com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroCor(novaCor));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido!");
        }
    }

}