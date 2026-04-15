package org.example;

public class MedievalFactory implements JogoFactory {
    @Override
    public Personagem criarPersonagem() {
        return new Cavaleiro();
    }

    @Override
    public Arma criarArma() {
        return new Espada();
    }

    @Override
    public Transporte criarTransporte() {
        return new Cavalo();
    }
}
