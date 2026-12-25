package maratonajavaAndre.Bintroducaoclasses.metodos.teste;

import maratonajavaAndre.Bintroducaoclasses.metodos.dominio.Microondas;

public class MicroondasTeste01 {
    static void main(String[] args) {
        Microondas micro = new Microondas();

        micro.setMarca("LG");
        micro.setPotencia(1000);
        micro.setCapacidade(15);
        //micro.setAquecer("Sim");

        System.out.println("O microondas:");
        System.out.println("MARCA: " + micro.getMarca());
        System.out.println("Potencia MAX.: " + micro.getPotencia());
        System.out.println("Capacidade em Litros = " + micro.getCapacidade());
        //System.out.println("Esta aquecendo? " + micro.getAquecer());


        micro.aquecer();
        micro.descongelar();
    }
}
