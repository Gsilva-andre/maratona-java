package maratonajavaAndre.Aintroducaoclasses.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.carro;

public class carroTest01 {
    static void main(String[] args) {
        carro carro1 = new carro();
        carro carro2 = new carro();

        carro1.modelo = "Fusca Bala";
        carro1.nome = "Sport";
        carro1.ano = 1969;

        carro2.ano = 1968;
        carro2.nome = "Mustang";
        carro2.modelo = "GT 500";


        carro2 = carro1;
        System.out.println("Carro 1");

        System.out.println(carro1.nome);
        System.out.println(carro1.ano);
        System.out.println(carro1.modelo);


        System.out.println("Carro 2");


        System.out.println(carro2.nome);
        System.out.println(carro2.ano);
        System.out.println(carro2.modelo);


    }
}
