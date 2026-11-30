package main;

import main.model.personagem.Personagem;
import main.model.personagem.concreto.Arqueiro;
import main.model.personagem.concreto.Curandeira;
import main.model.personagem.concreto.Mago;
import main.model.personagem.concreto.Guerreira;
import main.utils.Input;
import java.util.List;

public class Main {
    public static void main (String[] args) {

        Guerreira g1 = new Guerreira(Input.st("Nome da Guerreira: "));

        g1.receberDano(20);
        System.out.println("Vida de " + g1.getNome() + ": " + g1.getVida());

        System.out.println(g1.defender(20));
        System.out.println("Vida de " + g1.getNome() + ": " + g1.getVida());

        List<Personagem> equipe = List.of(
                new Arqueiro("Robin"),
                new Mago("Merlin"),
                new Curandeira("Retsu")
        );

        for (Personagem p: equipe) {
            p.atacar();
        }

        System.out.println(Personagem.total);

    }
}
