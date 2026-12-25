package maratonajavaAndre.Robo.dominio;

public class Robo_2 extends Robo_superclasse {

    public Robo_2(){
        nome = "XPT22";
        serie = 2;
        data = "23/12/2026";
        bat = 5;
    }
    public void soma(double a, double b){


        double resultado = a + b + 5;

        System.out.println("Resultado da Soma: " + resultado);
    }
}
