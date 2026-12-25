package maratonajavaAndre.Aintroducaoclasses.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.CanetaEstereografica;

public class CanetaEstereograficaTest01 {
    static void main(String[] args) {
        CanetaEstereografica c1 = new CanetaEstereografica();
        c1.setModelo("BIC");
        //c1.modelo = "BIC";


        c1.setPonta(0.5f);

        System.out.println("Tenho uma caneta: " + c1.getModelo() + " de ponta " + c1.getPonta());
    }

}
