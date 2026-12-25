package maratonajavaAndre.introducao;

public class Aula05EstrturasCondicionais01 {
    public static void main(String[] args){
        int idade = 15;
        boolean isAutorizadoCompraBebida = idade >= 18;
        // !
        if(isAutorizadoCompraBebida == false){
            System.out.println("Autorizado a compra bebida alcolica");
        }else {
            System.out.println("Nao autorizado a comprar bebida alcoolica");

        }

        if (!isAutorizadoCompraBebida){
            System.out.println("Nao autorizado a comprar bebida alcoolica");
        }
        /*boolean c = false;
        if(c == true){
            System.out.println("Dentro de algo que nunca deve ser feito");
        }
    */
        System.out.println("Fora do if");
    }

}
