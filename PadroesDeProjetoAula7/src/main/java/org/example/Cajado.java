package org.example;

public class Cajado implements Arma {
    @Override
    public void usar() {
        System.out.println("Cajado canaliza a energia mágica do ambiente!");
    }

    @Override
    public void guardar() {
        System.out.println("Mago apoia o Cajado no chão.");
    }

    @Override
    public void exibirInfo() {
        System.out.println("Arma: Cajado | Tipo: Mágica");
    }
}
