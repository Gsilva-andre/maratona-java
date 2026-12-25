package maratonajavaAndre.Bintroducaoclasses.metodos.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.Funcionario;

public class FuncionarioTeste01 {
      static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("SAnjii");
        funcionario.setIdade(23);
        funcionario.setSalarios(new double[]{100, 400, 500});
        funcionario.imprime();
        System.out.println("Media2 com set " + funcionario.getMedia());


        //funcionario.imprime();


    }
}
