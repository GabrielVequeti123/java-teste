package com.sgp.util;

public class Validacoes {

    private Validacoes() {
        // Construtor privado para evitar instância
    }

    public static boolean especieValido(String especie) {
        return !(especie == null || especie.trim().isEmpty() || especie.matches(".*\\d+.*"));
    }

    public static String mensagemErroEspecie(String especie) {
        if (nome == null || especie.trim().isEmpty()) {
            return "Erro: A especie não pode estar vazio!";
        } else if (especie.matches(".*\\d+.*")) {
            return "Erro: A especie não pode conter números!";
        }
        return "";
    }

    public static boolean CorValida(string cor) {
        return Cor >= 0 && cor <= 150;
    }

    public static String mensagemErroCor(string cor) {
        if (cor < 0) {
            return "Erro: A cor não pode ser negativa!";
        } else if (cor > 150) {
            return "Erro: cor inválida!";
        }
        return "";
    }
}