package maratonajavaAndre.Aintroducaoclasses.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.Estudante;

public class EstudanteTest02 {
    static void main(String[] args) {
        Estudante estudante = new Estudante();
        Estudante estudante02 = new Estudante();

        estudante.nome = "Sanji";
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
        System.out.println(estudante.nome);

        System.out.println("__________________");
        System.out.println(estudante02.idade);
        System.out.println(estudante02.sexo);
        System.out.println(estudante02.nome);

    }
}
