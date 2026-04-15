package org.example;

public class FantasiaFactory implements JogoFactory {
    @Override
    public Personagem criarPersonagem() {
        return new Mago();
    }

    @Override
    public Arma criarArma() {
        return new Cajado();
    }

    @Override
    public Transporte criarTransporte() {
        return new Dragao();
    }
}
