package maratonajavaAndre.Bintroducaoclasses.metodos.teste;


import maratonajavaAndre.Aintroducaoclasses.dominio.Musico;

public class MusicoTeste01 {
    static void main(String[] args) {
        Musico musico = new Musico();
        musico.nome = "Zé da viola";
        musico.idade = 76;
        musico.baget = 3948.89;


        musico.print();
    }
}
