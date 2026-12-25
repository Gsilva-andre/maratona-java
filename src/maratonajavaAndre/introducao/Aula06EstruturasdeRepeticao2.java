package maratonajavaAndre.introducao;

public class Aula06EstruturasdeRepeticao2 {
    static void main(String[] args) {

        int count = 0;

        while (count < 10){
            System.out.println(++count);
        }
        count = 0;
        do {
            System.out.println("dentro do do-while"+ ++count);
        }while (count < 10);
    }
}
