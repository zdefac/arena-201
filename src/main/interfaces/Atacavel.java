package main.interfaces;

public interface Atacavel {
    void receberDano (int dano);

    public class Caixa implements Atacavel {
        private int resistencia = 30;

        @Override
        public void receberDano (int dano) {
            resistencia =- dano;
        }
    }

    public class Barril implements Atacavel {

        @Override
        public void receberDano(int dano) {

        }
    }

}
