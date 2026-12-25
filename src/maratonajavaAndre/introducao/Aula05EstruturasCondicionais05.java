package maratonajavaAndre.introducao;

public class Aula05EstruturasCondicionais05 {

    public void main(String[] args) {

        byte dia = 2;

        switch (dia) {
            default:
                System.out.println("Opcao invalida");
                break;

            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("Terca");
                break;
            case 4:
                System.out.println("Quarta");
                break;
            case 5:
                System.out.println("Quinta");
                break;
            case 6:
                System.out.println("Sexta");
                break;
            case 7:
                System.out.println("Sabado");
                break;
        }
        String sexo = "F";
        switch (sexo){
            case "M":
                System.out.println("Homem");
                break;
            case "F":
                System.out.println("Mulher");
                break;

            default:
                System.out.println("Invalido");
                break;
        }
    }
}