package maratonajavaAndre.Aintroducaoclasses.dominio;

public class CanetaEstereografica {
    private String modelo;
    private float ponta;


    // CRIA METODO PUBLIC

    public String getModelo(){
        return this.modelo;
    }

    public void setModelo(String m){
        this.modelo = m;
    }

    public float getPonta(){
        return this.ponta;
    }

    public void setPonta(float p){
        this.ponta = p;

    }

    public void mostratela(){
        System.out.println("Sobre a caneta: ");
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Ponta: " + this.getPonta());
    }
}
