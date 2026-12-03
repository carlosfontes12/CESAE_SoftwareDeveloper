package Ex04;


public class Main {

    public static void main(String[] args) {

        Circulo circulo1 = new Circulo("Amarelo", 3 );
        Circulo circulo2 = new Circulo("Preto", 6 );



        // chama o objecto e depois o metodo ficando circulo1.perimentro
        System.out.println("Perimetro do circulo 1: " + circulo1.perimentro());
        System.out.println("Area do circulo 1: " + circulo1.area());

        System.out.println("====================================");

        System.out.println("Perimetro do circulo 2: " + circulo2.perimentro());
        System.out.println("Area do circulo 2: " + circulo2.area());

        // iniciar as variaveis
        double p1 = circulo1.perimentro();
        double p2 = circulo2.perimentro();
        double a1 = circulo1.area();
        double a2 = circulo2.area();

        //comparar qual tem o perimetro maior
        if (p1>p2){
            System.out.println("====================================");
            System.out.println("O circulo 1 é maior do que o segundo.");
            System.out.println("Perimentro do circulo: " + p1);
        }else{
            System.out.println("====================================");
                System.out.println("O circulo 2 é maior do que o primeiro.");
                System.out.println("Perimentro do circulo: " + p2);
                }

        // comparar qual tem a area maior
        if (a1>a2){
            System.out.println("O circulo 1 é tem a area maior do que o segundo.");
            System.out.println("Area do circulo: " + a1);
        }else{
                System.out.println("O circulo 2  tem a area maior do que o primeiro.");
                System.out.println("Area do circulo: " + a2);
            }
        }

    }

