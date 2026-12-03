package Ex10;

public class Main {

    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("45454545454545554555", "Carlos Fontes");
        ContaBancaria conta2 = new ContaBancaria("12511515155515555115", "Andre Pereira");
        ContaBancaria conta3 = new ContaBancaria("87855456464846516545", "Sando Nascimento");


        System.out.println("===== DEPOSITO =====");
        conta1.depositar(3500);
        conta2.depositar(1500);
        conta3.depositar(1000);

        System.out.println("===== LEVANTAMENTO =====");
        conta1.levantar(500);
        conta2.levantar(250);
        conta3.levantar(125);

        System.out.println("==== DADOS ATUALIZADOS ====");
        System.out.println(conta1.getSaldo());
        System.out.println(conta2.getSaldo());
        System.out.println(conta3.getSaldo());

        System.out.println("=================");

        conta1.levantar(4000);
        conta2.levantar(4000);
        conta3.levantar(4000);

        System.out.println("TRANSFERENCIA");

        conta1.transferencia("45454545454545554555", 500);
        conta2.transferencia("12511515155515555115", 350);
        conta3.transferencia("87855456464846516545", 150);

        System.out.println(conta1.getSaldo());
        System.out.println(conta2.getSaldo());
        System.out.println(conta3.getSaldo());

        System.out.println("=================");

        conta1.transferencia("45454545454545554555", 3500);
        conta2.transferencia("12511515155515555115", 3050);
        conta3.transferencia("87855456464846516545", 2500);

        System.out.println(conta1.getSaldo());
        System.out.println(conta2.getSaldo());
        System.out.println(conta3.getSaldo());




    }
}
