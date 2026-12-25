import java.io.*;

class ExPara {
    public static void main(String[] args) {

        BufferedReader entrada;
        entrada = new BufferedReader(
                new InputStreamReader(System.in)
        );

        float numero, media, soma;
        int cont;

        soma = 0f;

        try {
            for (cont = 0; cont < 3; cont++) {

                System.out.print("Digite o número: ");
                numero = Float.parseFloat(entrada.readLine());

                soma = soma + numero;
            }

            media = soma / cont;

            System.out.println("Média: " + media);

        } catch (Exception e) {
            System.out.println("Ocorreu um erro durante a leitura!");
        }
    }
}