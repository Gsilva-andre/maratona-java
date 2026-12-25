package maratonajavaAndre.Robo.dominio.teste;

import maratonajavaAndre.Robo.dominio.Robo;
import maratonajavaAndre.Robo.dominio.Robo_2;

public class RoboTeste01 {

    public static void main (String[] args){

        Robo robo1 = new Robo();
        robo1.mostraTudo();
        System.out.println("\n-----Operações------");

        robo1.soma(10,5);
        robo1.subtrair(10, 5);
        robo1.multiplica(10,5);
        robo1.divide(10,5);
        robo1.soma(20,10);

        System.out.println("\n-----Segundo Robo ------");

        Robo_2 robo2 = new Robo_2();
        robo2.soma(10.5,20.5);
    }
}
