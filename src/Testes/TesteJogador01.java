package Testes;

import Dominio.Jogador;
import Dominio.Time;

public class TesteJogador01 {
    public static void main(String[] args) {
        Jogador jogado1 = new Jogador("Pele");
        Time time = new Time("Selecao Brasileira");

        jogado1.setTime(time);

        jogado1.imprimir();
    }
}