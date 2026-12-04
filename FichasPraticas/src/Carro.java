package FichaPraticaPoo2.Ex01;

public class Carro {

    private String marca;
    private String modelo;
    private String cor;
    private int anoFabrico;
    private int potencia;
    private int cilindrada;
    private String tipoCombustivel;
    private double consumoLitros100Km;

    //constructor
    public Carro(String marca, String modelo, String cor, int anoFabrico, int potencia, int cilindrada, String tipoCombustivel, double consumoLitros100Km) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.tipoCombustivel = tipoCombustivel;
        this.consumoLitros100Km = consumoLitros100Km;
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

    public int getPotencia() {
        return potencia;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public double getConsumoLitros100Km() {
        return consumoLitros100Km;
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

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }

    public void setConsumoLitros100Km(double consumoLitros100Km) {
        this.consumoLitros100Km = consumoLitros100Km;
    }

    //enum para os tipos de combustivel disponíveis
    enum TipoCombustivel {
        GASOLINA, DIESEL, GPL
    }

    //método para ligar o carro
    public void ligar() {
        int idade = 2026 - anoFabrico;

        if (idade > 30 && tipoCombustivel.equals("DIESEL")) {
            System.out.println("Deita um pouco de fumo... Custa a pegar... O carro está ligado! Vrum-vrum-vrum");
        } else if (idade > 30 && !tipoCombustivel.equals("DIESEL")) {
            System.out.println("Custa a pegar... O carro está ligado! Vrum-vrum-vrum");
        } else if (idade <= 30 && potencia >= 250) {
            System.out.println("O carro está ligado! VRUUMMMMMMMMMM");
        } else {
            System.out.println("O carro está ligado! Vruuummmm");
        }

    }
}
