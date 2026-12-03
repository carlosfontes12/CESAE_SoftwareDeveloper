package Ex06;

public class Livro {

    private String titulo;
    private String autor;
    private String categoria;
    private int numeroPaginas;
    private String isbn;

    public Livro(String titulo, String autor, String categoria, int numeroPaginas, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void exibirDetalhes(){
        System.out.println("Titulo:" + getTitulo());
        System.out.println("Autor:" + getAutor());
        System.out.println("Categoria:" + getCategoria());
        System.out.println("Numero de paginas:" + getNumeroPaginas());
        System.out.println("ISBN:" + getIsbn());
    }
}
