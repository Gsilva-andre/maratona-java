package maratonajavaAndre.introducao;

public class Aula06EstruturasdeRepeticao {

    public static void main(String[] args){


        //while, do while, for

        int count = 0;
        while(count < 10){
            System.out.println(++count);

        }count = -1;
        do{
            System.out.println("dentro do "+ ++count);
        }while (count <10);
    }
}
