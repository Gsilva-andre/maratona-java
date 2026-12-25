package maratonajavaAndre.introducao;
import java.util.Scanner; // importar funcao ler teclado


public class SistemadeBanco {
    public void main (String[] args){

        Scanner sc = new Scanner(System.in);//Scanner é o tipo de classe
        //sc é o nome da variavel
        //new  cria um objeto na memória//
        //Scanner(...) chama o construtor da classe
        //System.in  define de onde vem a entrada







        double saldo = 1000.0;
        int opcao;



        do {
            System.out.println("\n===  Menu Banco   ===");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - TRansferir");
            System.out.println("5 - Sair");
            System.out.print("Escolha");


            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Saldo Atual: R$ " + saldo);

                }
                case 2 -> {
                    System.out.println("Valor para Deposito: ");
                    double deposito = sc.nextDouble();

                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Deposito realizado");

                    } else {
                        System.out.println("Valor invalido");
                    }
                }

                case 3 -> {
                    System.out.println("Valor para Saque: ");
                    double saque = sc.nextDouble();

                    if (saque > saldo) {
                        System.out.println("Saldo insuficiente! ");
                    } else if (saque <= 0) {
                        System.out.println("Valor Invalido");

                    } else {
                        saldo -= saque;
                        System.out.println("Saque Realizado");

                    }
                }
                case 4 -> {
                    System.out.println("Valor para transferencia: ");
                    double transferencia = sc.nextDouble();


                    System.out.println("Tipo de conta [1]conta corrente\n [2]conta poupança");
                    int tipoConta = sc.nextInt();

                    switch (tipoConta) {
                        case 1 -> System.out.println("Trasnferindo Para Conta Corrente");
                        case 2 -> System.out.println("Trasnfereindo Para Conta Poupança");
                        default -> {
                            System.out.println("Tipo de conta invalida");
                            break;
                        }
                    }

                    if (transferencia > saldo) {
                        System.out.println("Saldo Insulfuciente");

                    } else {
                        saldo -= transferencia;
                        System.out.println("Transferencia Realizada");
                    }

                }

                case 5 -> {
                    System.out.println("Encerrando Sistema...");

                }
                default -> {
                    System.out.println("Opcacao Invalida");

                }



            }
        }
        while (opcao != 5);
        sc.close();
    }
}
