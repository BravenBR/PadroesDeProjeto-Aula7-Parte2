package org.example;

public class NaveEspacial implements Transporte{
    @Override
    public void viajar() {
        System.out.println("Nave Espacial ativa os propulsores de dobra interestelar!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Transporte: Nave Espacial | Tema: Futurista");
    }
}
