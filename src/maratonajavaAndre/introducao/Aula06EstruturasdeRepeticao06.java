package maratonajavaAndre.introducao;

public class Aula06EstruturasdeRepeticao06 {
    // dado o valor  de um carro, descubra em quantas vezes ele pode ser parcelado?
    // condicao valor da parcela >= 1000
    static void main(String[] args) {

                double valorTotal = 30000;
                 for (int parcela = 1; valorTotal / parcela >= 1000; parcela++){

                        System.out.println("Parcela" + parcela+ " R$" + (valorTotal / parcela));
                    }

        }
    }

