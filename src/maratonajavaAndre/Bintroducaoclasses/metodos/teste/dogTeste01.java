package maratonajavaAndre.Bintroducaoclasses.metodos.teste;


import maratonajavaAndre.Bintroducaoclasses.metodos.dominio.dog;

public class dogTeste01 {
    static void main(String[] args) {
        dog Dog = new dog();
        Dog.setNome("MIKA");
        Dog.setIdade (4);
        Dog.setPeso(new double[]{4, 2, 8});
        Dog.print();

    }
}
