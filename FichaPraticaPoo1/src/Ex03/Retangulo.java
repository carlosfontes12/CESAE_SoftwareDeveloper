package Ex03;

public class Retangulo {

    private String cor;
    private int largura;
    private int altura;

    // metodo
    public Retangulo(String cor, int largura, int altura){
        this.cor=cor;
        this.largura=largura;
        this.altura=altura;
    }

    public int calcularArea() {
        int area = this.largura * this.altura;
        return area;
    }

    public int calcularPerimetro() {
        int perimetro = this.largura + this.largura + this.altura + this.altura;
        return perimetro;
    }




    //gets
       public String getCor(){
        return cor;
       }

    public int getLargura(){
        return largura;
    }

    public int getAltura(){
        return altura;
    }
}
