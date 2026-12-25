package maratonajavaAndre.Bintroducaoclasses.metodos.dominio;

public class dog {

    private String nome;
    private double [] peso;
    private double media = 0;
    private int idade;

    public void print(){
        System.out.println(this.nome);
        System.out.println(this.idade);

        if(peso == null){
            return;
        }
        for (double peso : peso){
            System.out.println(peso + "");
        }
        imprimeMediaPeso();
    }
    public void imprimeMediaPeso(){
        if (peso  == null){
            return;
        }

        for (double peso : peso){
            media += peso;
        }

        media /= peso.length;
        System.out.println("\nMedia do peso "+ media);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double[] getPeso() {
        return peso;
    }

    public void setPeso(double[] peso) {
        this.peso = peso;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
