package FichaPraticaPoo2.Ex01;

public class Main {

    public static void main(String[] args) {

        Carro carro1 = new Carro ("Fiat", "Stilo", "cinzento", 1850, 120, 1600, "GASOLINA", 6.5);
        Carro carro2 = new Carro ("Kia", "Ceed", "cinzento", 1850, 140, 1600, "DIESEL", 5.0);
        Carro carro3 = new Carro ("BMW", "M3", "preto", 2020, 450, 3000, "GASOLINA", 10.0);
        Carro carro4 = new Carro ("Audi", "A4", "branco", 2015, 200, 2000, "DIESEL", 6.0);


        // chamar o metodo ligar. colocasse a variavel e depois a funçao
        carro1.ligar();
        System.out.println("-----");
        carro2.ligar();
         System.out.println("-----");
        carro3.ligar();
        System.out.println("-----");
        carro4.ligar();
    }
}
