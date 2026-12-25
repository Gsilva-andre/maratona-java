package maratonajavaAndre.Aintroducaoclasses.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.Estudante;

public class EstudanteTest01 {
    static void main(String[] args) {
        Estudante estudante = new Estudante();
        estudante.nome = "Lufty";
        estudante.idade = 21;
        estudante.sexo = 'M';
        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);

    }
}
