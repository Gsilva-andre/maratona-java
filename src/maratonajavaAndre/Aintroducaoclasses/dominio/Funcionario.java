package maratonajavaAndre.Aintroducaoclasses.dominio;

public class Funcionario {
    private String nome;
    private int idade;
    private double [] salarios;
    private double media;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalarios() {
        return salarios;
    }

    public void setSalarios(double[] salarios) {
        this.salarios = salarios;
    }

    public double getMedia() {
        return media;
    }



    public void imprime(){
        System.out.println(this.idade);
        System.out.println(this.nome);
        if(salarios == null) {
            return;
        }

            for (double salario : salarios) {
                System.out.print(salario + " ");
            }

        imprimeMediaSalarial();

    }

    public void imprimeMediaSalarial() {
        if (salarios == null) return;

        double soma = 0; // Variável local limpa a cada execução
        for (double salario : salarios) {
            soma += salario;
        }
        this.media = soma / salarios.length;

        System.out.println("\nFuncionario.java >  Média salarial: " + this.media);
    }
}
