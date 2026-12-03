package Ex07;

public class Main {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Carlos", 39, "carlos@gmail.com", "programação", 15);
        Aluno aluno2 = new Aluno("Ana", 38, "ana@gmail.com", "design", 7.50);

        System.out.println("Aluno 1: "+ aluno1.isSituacaoAprovacao());
        System.out.println("Aluno 2: "+ aluno2.isSituacaoAprovacao());
    }
}
