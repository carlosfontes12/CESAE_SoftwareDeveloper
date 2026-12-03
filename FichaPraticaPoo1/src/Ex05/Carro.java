package Ex05;

public class Carro {

    private String marca;
    private String modelo;
    private String cor;
    private int anoFabrico;

    //constructor


    public Carro(String marca, String modelo, String cor, int anoFabrico) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
    }

    //gets
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public int getAnoFabrico() {
        return anoFabrico;
    }

    //sets

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setAnoFabrico(int anoFabrico) {
        this.anoFabrico = anoFabrico;
    }

    public void ligar(){
        System.out.println("O " +marca+" "+modelo+" "+cor+ " está ligado.");
    }
}
