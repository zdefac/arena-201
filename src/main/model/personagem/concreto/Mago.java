package main.model.personagem.concreto;

import main.model.personagem.Personagem;

public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome);
    }

    @Override
    public void atacar() {
        System.out.println(nome + " lança fogo!");
    }

    @Override
    public void habilidadeEspecial() {
        System.out.println(nome + " some!");
    }

}
