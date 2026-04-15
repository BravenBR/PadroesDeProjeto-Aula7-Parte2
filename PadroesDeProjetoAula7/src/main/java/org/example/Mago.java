package org.example;

public class Mago implements Personagem {
    @Override
    public void atacar() {
        System.out.println("Mago lança um feitiço devastador!");
    }

    @Override
    public void defender() {
        System.out.println("Mago conjura uma barreira mística!");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Personagem: Mago | Tema: Fantasia");
    }
}
