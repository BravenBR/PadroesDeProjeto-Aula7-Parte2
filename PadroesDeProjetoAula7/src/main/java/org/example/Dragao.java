package org.example;

public class Dragao implements Transporte {
    @Override
    public void viajar() {
        System.out.println("Dragão levanta voo rasgando os céus com suas asas gigantes!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Dragão | Tema: Fantasia");
    }
}
