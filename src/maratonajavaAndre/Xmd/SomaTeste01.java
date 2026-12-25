import java.io.*;

class ExSoma {
    public static void main(String[] args) {

        BufferedReader entrada;
        entrada = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int valor1, valor2, soma;

        try {
            System.out.println("Qual o primeiro valor?");
            valor1 = Integer.parseInt(entrada.readLine());

            System.out.println("Qual o segundo valor?");
            valor2 = Integer.parseInt(entrada.readLine());

            soma = valor1 + valor2;

            System.out.println("A soma é: " + soma);

        } catch (Exception e) {
            System.out.println("Ocorreu um erro durante a leitura!");
        }
    }
}