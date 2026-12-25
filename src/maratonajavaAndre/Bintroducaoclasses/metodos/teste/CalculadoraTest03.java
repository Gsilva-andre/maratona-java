package maratonajavaAndre.Bintroducaoclasses.metodos.teste;

import maratonajavaAndre.Bintroducaoclasses.metodos.dominio.Calculadora;

public class CalculadoraTest03 {
    static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        double result = calculadora.divideDoisNumeros(20,0);
        System.out.println(result);
        System.out.println(calculadora.divideDoisNumeros02(20,2));
        System.out.println("-------------------");
        calculadora.imprimeDivisaDeDoiNumeros(86,0);
    }
}
