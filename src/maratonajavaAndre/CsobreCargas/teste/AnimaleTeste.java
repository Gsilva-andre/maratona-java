package maratonajavaAndre.CsobreCargas.teste;


import maratonajavaAndre.CsobreCargas.dominio.Animale;

public class AnimaleTeste  {
    public static void main (String[] args){
        Animale animale  = new Animale();
        animale.init("Makamandrave2", "TV", 12, "acao" );

        animale.imprime();
    }
}
