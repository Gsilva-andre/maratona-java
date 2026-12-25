package maratonajavaAndre.Aintroducaoclasses.teste;

import maratonajavaAndre.Aintroducaoclasses.dominio.VendedorCarro;

public class VendedorCarroTeste01 {
    static void main(String[] args) {
        VendedorCarro vendedorCarro = new VendedorCarro();

        vendedorCarro.nome = "Vanderlei";
        vendedorCarro.idade = 46;
        vendedorCarro.TotalVendas = new int []{23, 12, 98,32,46,87,36,92};

        vendedorCarro.print();
    }
}
