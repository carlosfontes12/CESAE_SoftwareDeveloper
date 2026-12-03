package EX02;

public class Edificio {

    private String nome;
    private String rua;
    private String cidade;
    private String corFachada;
    private int numeroAndares;
    private boolean temGaragem;


// metodo
public Edificio (String nome, String rua, String cidade, String corFachada, int numeroAndares, boolean temGaragem){
    this.nome = nome;
    this.rua = rua;
    this.cidade = cidade;
    this.corFachada = corFachada;
    this.numeroAndares = numeroAndares;
    this.temGaragem = temGaragem;
   }

// gets
public String getNome(){
    return nome;
}

public String getRua(){
    return rua;
}

public String getCidade(){
    return cidade;
}

public String getcorFachada(){
    return corFachada;
}

public int getnumeroAndares(){
    return numeroAndares;
}

public boolean gettemGaragem(){
    return temGaragem;
}

public void setcorFachada(String corFachada){
   this.corFachada=corFachada;
}
}