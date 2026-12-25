import java.io.*;

class ExFloyd {
    public static void main(String[] args) {

        BufferedReader entrada;
        entrada = new BufferedReader(
                new InputStreamReader(System.in)
        );

        int m;

        try {
            System.out.print("Digite o número de linhas: ");
            m = Integer.parseInt(entrada.readLine());

            for (int linha = 1; linha <= m; linha++) {

                // Espaçamento visual
                for (int espaco = 1; espaco < linha; espaco++) {
                    System.out.print("    ");
                }

                // Geração dos números
                for (int coluna = linha; coluna <= m; coluna++) {

                    int valor = ((coluna - 1) * coluna) / 2 + linha;

                    System.out.print(valor + "\t");
                }

                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Ocorreu um erro!");
      }
    }
}