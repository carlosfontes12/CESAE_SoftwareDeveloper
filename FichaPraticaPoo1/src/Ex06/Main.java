package Ex06;

public class Main {

    public static void main(String[] args) {

        Livro livro1 = new Livro("A maré da Sorte","Carlos Fontes", "Animação", 136, "123456789101112");
        Livro livro2 = new Livro("A maré do azar","Carlos Fontes", "Animação", 156, "5485478264841485");


        System.out.println("||||  Livro 1  ||||");
        livro1.exibirDetalhes();
        System.out.println("=================");
        System.out.println("||||  Livro 2  ||||");
        livro2.exibirDetalhes();
    }

}
