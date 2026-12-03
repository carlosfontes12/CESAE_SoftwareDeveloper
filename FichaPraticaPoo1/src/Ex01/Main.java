package Ex01;

public class Main {

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Carlos", 39, 1.65);
        Pessoa pessoa2 = new Pessoa("Robson", 27, 1.75);
        Pessoa pessoa3 = new Pessoa("Egwaldino", 26, 1.85);
        Pessoa pessoa4 = new Pessoa("Rafael", 33, 1.72);


        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

        System.out.println("========================");

        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());

        System.out.println("========================");

        System.out.println(pessoa3.getNome());
        System.out.println(pessoa3.getIdade());
        System.out.println(pessoa3.getAltura());

        System.out.println("========================");

        System.out.println(pessoa4.getNome());
        System.out.println(pessoa4.getIdade());
        System.out.println(pessoa4.getAltura());

    }
}
