package Ex09;

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario1 = new Funcionario("Carlos", "carlos@gmail.com", "Informatica", 1000.00);

        System.out.println("====== DADOS =====");
        System.out.println("Nome: " + funcionario1.getNome());
        System.out.println("Email: " + funcionario1.getEmail());
        System.out.println("Departamento: " + funcionario1.getDepartamento());
        System.out.println("Salario: " + funcionario1.getSalario());


        // ao chamar a funçao salario, temos de dar um valor, neste caso 10, que vai ser o aumento
        funcionario1.aumentarSalario(10);

        System.out.println("====== DADOS ATUALIZADOS =====");
        System.out.println("Nome: " + funcionario1.getNome());
        System.out.println("Email: " + funcionario1.getEmail());
        System.out.println("Departamento: " + funcionario1.getDepartamento());
        System.out.println("Salario: " + funcionario1.getSalario());

    }
}
