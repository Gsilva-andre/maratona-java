package maratonajavaAndre.Robo.dominio;

public class Robo extends Robo_superclasse {
    //Construtor padrao
    public Robo(){
        nome = "XPT11";
        serie = 0;
        data = "00/00/0000";
        bat = 5;
    }
    //Construtor com parametros
    public Robo(String nome, int serie, String data){
            this.nome = nome;
            this.serie = serie;
            this.data = data;
            this.bat = 5;
    }
    //Altera o nome do robo
    public String mostraNome(){
        return nome;
    }
    //Mostra todas as informaçoes
    public void mostraTudo(){
        System.out.println("Robo chama-se:" + nome);
        System.out.println("Serie: " + serie);
        System.out.println("Data: " + data);
        System.out.println("Bateria: " + bat);

    }
    //Metodo  auxiliar para controlar a bateria
    private boolean verificaBateria(){

        if (bat <= 0){
            System.out.println("Robo danificado!");
            return false;
        }
        return true;
    }

    private void consumirBateria(){
        bat--;

        System.out.println("Nivel da bateria " + bat);

        if (bat == 1){
            System.out.println("Bateria fraca recarrega! ");
        }
        if (bat == 0){
            System.out.println("Robo danificado!");

        }
    }
    //soma
    public void soma(int a, int b){
        if (!verificaBateria()){
            return;
        }
        int resultado = a + b;

        System.out.println("Resultado da soma: " + resultado);

        consumirBateria();
    }
    //subtracao
    public void subtrair(int a, int b){
        if (!verificaBateria()){
            return;
        }
        int resultado = a - b;

        System.out.println("Resultado da subtracao " + resultado);

        consumirBateria();
    }
    //multiplicacao
    public void multiplica(int a, int b){

        if(!verificaBateria()){
            return;
        }

        int resultado = a * b;

        System.out.println("Resultado da multiplicao " + resultado);

        consumirBateria();
    }
    //divisao
    public void divide(int a, int b){

        if(!verificaBateria()){
            return;
        }

        if (b == 0){
            System.out.println("Erro divisao por 0");
            return;
        }


        int resultado = a / b;

        System.out.println("Resultado da divisao " + resultado);

        consumirBateria();
    }


}
