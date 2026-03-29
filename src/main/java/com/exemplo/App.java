package com.exemplo;

public class App {

    public static void main(String[] args) {
        App app = new App();
        String resultado = app.saudacao("Mundo");
        System.out.println(resultado);
    }

    public String saudacao(String nome) {
        return "Olá, " + nome + "! Bem-vindo ao Maven!";
    }
}
