package Ex04;

public class Circulo {

    private String cor;
    private int raio;

    public Circulo(String cor, int raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public double perimentro() {
      double perimentro=0;
      perimentro = (2 * 3.14)*raio;
      return  perimentro;
  }

    public double area() {
        double area=0;
        area = ((raio * raio)* 3.14);
        return  area;
    }

    public String getCor() {
        return cor;
    }

    public int getRaio() {
        return raio;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setRaio(int raio) {
        this.raio = raio;
    }
}

