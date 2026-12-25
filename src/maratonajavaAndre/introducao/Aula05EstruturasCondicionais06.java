package maratonajavaAndre.introducao;

public class Aula05EstruturasCondicionais06 {
    static void main() {
        //Utilizando switch e dados os valore de 1 a 7, imprima se é dia util ou fim de semana
        //Considerando 1 como Domingo
        byte dia = 4;

        switch (dia){
            case 1:
            case 2:
                System.out.println("FDS");
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Dia Util");
                break;
            default:
                System.out.println("opcao invalida");
                break;

        }
    }
}
