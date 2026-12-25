
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MatrizRaiz {

    public static void main(String[] args) {

        int[][] G = new int[6][2];

        double prod;

        BufferedReader entrada = new BufferedReader(
                new InputStreamReader(System.in)
        );

        try {

            for (int i = 0; i < 6; i++) {

                prod = 1;

                for (int j = 0; j < 2; j++) {

                    System.out.println(
                            "Entre com o valor de cada celula[" + i + "][" + j + "]:"
                    );

                    G[i][j] = Integer.parseInt(entrada.readLine());

                    prod = prod * G[i][j];
                }

                System.out.println(
                        "Linha " + i + ": " + Math.sqrt(prod)
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Ocorreu um erro durante a leitura!"
            );
        }
    }
}
