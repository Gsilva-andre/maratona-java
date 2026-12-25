package maratonajavaAndre.Dconstrutores.dominio.teste;

import maratonajavaAndre.Dconstrutores.dominio.Anime;

public class AnimeTeste01 {
    static void main(String[] args) {
        Anime anime = new Anime();

        anime.init2("MArydoa2","TV", 12, "Ação");

        anime.print();
    }
}
