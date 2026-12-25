package maratonajavaAndre.Aintroducaoclasses.dominio;

public class VendedorCarro {
    public String nome;
    public int idade;
    public int [] TotalVendas;


    public void print(){
        System.out.println(this.nome);
        System.out.println(this.idade);



        if(TotalVendas == null){
            return;
        }
        for (int Totvendas : TotalVendas){
            System.out.println(Totvendas +"  ");
        }
        int media = 0;
        for( int totvendas : TotalVendas){
            media += totvendas;
        }
        media /= TotalVendas.length;
        System.out.println("\nMedia de carros vendidos = "+ media);
    }


}

