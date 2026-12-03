package EX02;

import Ex01.Pessoa;

public class Main {
    public static void main(String[] args) {

        //2A
        Edificio edificio1 = new Edificio("Edificio: Santo Lenho", "Rua do Santo Lenho", "Maia", "Beje", 7, true);

        //2B
        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getcorFachada());
        System.out.println(edificio1.getnumeroAndares());
        System.out.println(edificio1.gettemGaragem());
        System.out.println("====================================");

        //2C
        edificio1.setcorFachada("Laranja");
        //2D
        System.out.println(edificio1.getNome());
        System.out.println(edificio1.getRua());
        System.out.println(edificio1.getCidade());
        System.out.println(edificio1.getcorFachada());
        System.out.println(edificio1.getnumeroAndares());
        System.out.println(edificio1.gettemGaragem());

        //2E
        // edificio1.setrua; não dá pq nao foi definido no inicio



    }
}
