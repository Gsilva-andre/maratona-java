package maratonajavaAndre.Eblocodeinicializacao.domain;

import java.sql.SQLOutput;

public class Anime {
    private String nome;
    private static int[] episodios;

    static {
        System.out.println("Dentro do bloco de inicialização estatico 1");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++){
            episodios[i] = i+1;
        }
    }
    static {
        System.out.println("Dentro do bloco de inicializacao estatico 2");

    }
    static {

        System.out.println("Dentro do bloco de inicializacao estatico 3");
    }
    {
        System.out.println("Fora  do bloco de inicializacao estatico");
    }
    public Anime(String nome){ this.nome = nome;}

    public Anime() {
        for(int episodio: Anime.episodios){
            System.out.println(episodio + " ");
        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

       public static int[] getEpisodios() {
        return episodios;
    }

}
