package maratonajavaAndre.CsobreCargas.teste;

import maratonajavaAndre.CsobreCargas.dominio.Anime;

public class AnimeTeste01 {
    static void main(String[] args) {
        Anime anime = new Anime();

        anime.init2("MArydoa2","TV", 12, "Ação");

        anime.print();
    }
}
