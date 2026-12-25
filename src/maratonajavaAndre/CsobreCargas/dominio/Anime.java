package maratonajavaAndre.CsobreCargas.dominio;

public class Anime {
    private  String tipo;
    private int episodios;
    private String nome;
    private String genero;
    private String estudio;


// SOBRECARGA DE MÉTODOS
// - Métodos com o mesmo nome.
// - O tipo de retorno não diferencia uma sobrecarga.
// - O modificador de acesso (public, private, etc.) também não.
// - A lista de parâmetros deve ser diferente:
//      * quantidade de parâmetros;
//      * tipo dos parâmetros;
//      * ou ordem dos tipos dos parâmetros.
// - Não pode haver ambiguidade entre as assinaturas dos métodos.

    // METHOD OVERLOADING
// - Methods with the same name.
// - The return type does not distinguish an overloaded method.
// - The access modifier (public, private, etc.) also does not.
// - The parameter list must be different:
//      * number of parameters;
//      * parameter types;
//      * or the order of parameter types.
// - There must be no ambiguity between method signatures.



    public void init(String nome, String tipo, int episodios){
        this.nome = nome;
        this.tipo = tipo;
        this.episodios = episodios;
        this.genero = genero;

    }

    public Anime(){
        System.out.println("Dentro do construtor sem  argumentos");
    }
    public void init2(String nome, String tipo, int episodios, String genero){
        this.genero = genero;
        this.init(nome,tipo,episodios);
     }


    public void print(){
        System.out.println(this.nome);
        System.out.println(this.tipo);
        System.out.println(this.episodios);
        System.out.println(this.genero);
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }
    public void setTipo (String tipo){
        this.tipo = tipo;

    }

    public String getTipo(){
        return this.tipo;
    }

    public void setEpisodios(int episodios){
        this.episodios = episodios;
    }

    public int getEpisodios(){
        return this.episodios;
    }
}

