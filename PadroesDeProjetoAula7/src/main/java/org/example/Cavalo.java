package org.example;

public class Cavalo implements Transporte {
    @Override
    public void viajar() {
        System.out.println("Cavalo galopa velozmente pelos campos do reino!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Cavalo | Tema: Medieval");
    }
}
