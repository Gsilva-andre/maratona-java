package maratonajavaAndre.Gassociacao.teste;

import maratonajavaAndre.Gassociacao.dominio.Jogador;

public class JogadorTeste01 {
    static void main() {
        Jogador jogador1 = new Jogador("Pele");
        Jogador jogador2 = new Jogador("Romario");
        Jogador jogador3 = new Jogador("Cafu");

        Jogador[] jogadores = {jogador1,jogador2,jogador3};

        for (Jogador jogador : jogadores){
            jogador.imprime();
        }

    }
}
