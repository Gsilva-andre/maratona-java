package maratonajavaAndre.Bintroducaoclasses.metodos.dominio;

public class Microondas {
    private String marca;
    private int potencia;
    private int capacidade;
    private boolean aquecendo;

    public void aquecer(){
        aquecendo = true;
        System.out.println(" Aquecendo alimento...");

    }
    public boolean isAquecendo() {

        return aquecendo;
    }

    public void setAquecendo(boolean aquecendo) {

        this.aquecendo = aquecendo;
    }

    public void tiraodor(){
        System.out.println("Aguarde tirando odor...");
    }

    public void descongelar() {
        if (aquecendo){
            System.out.println("Nao pode descongelar enquanto esta aquecendo");
        return;
    }
        System.out.println("Descongelando Alimento ");
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        if(potencia < 100 || potencia > 1000){
            System.out.println("potencia invalida !!! " + potencia + "W");
            return;
        }else {
            System.out.println("Potencia definida com sucesso");
        }

        this.potencia = potencia;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
}
