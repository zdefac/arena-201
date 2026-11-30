package main.model.personagem;

import main.interfaces.Atacavel;

public abstract class Personagem implements Atacavel {
    public static int total = 0;
    protected String nome;
    protected int vida = 100;

    public Personagem (String nome) {
        this.nome = nome;
        total =+ 1;
    }

    public void atacar () {
        System.out.println(nome + " ataca.");
    }

    public void curar () {
        vida = vida + 10;
    }

    public void curar (int cura) {
        vida = vida + cura;
    }

    public abstract void habilidadeEspecial ();



    public void receberDano(int dano) {
        vida = vida - dano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
}
