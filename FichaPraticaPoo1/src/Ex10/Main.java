package Ex10;

public class Main {

    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("11111111111111111111", "Carlos Fontes");
        ContaBancaria conta2 = new ContaBancaria("222222222222222222222", "Andre Pereira");
        ContaBancaria conta3 = new ContaBancaria("333333333333333333333", "Sando Nascimento");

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

        System.out.println("===== TRANSFERENCIA =====");

        conta1.transferencia(conta2, 500);
        conta2.transferencia(conta3, 350);
        conta3.transferencia(conta1, 150);

        System.out.println("==== DADOS ATUALIZADOS ====");
        System.out.println("Conta1: " + conta1.getSaldo());
        System.out.println("Conta2: " + conta2.getSaldo());
        System.out.println("Conta3: " + conta3.getSaldo());

    }
}
