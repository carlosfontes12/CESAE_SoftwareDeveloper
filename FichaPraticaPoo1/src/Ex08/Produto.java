package Ex08;

public class Produto {

    private String nome;
    private double preco;
    private int quantidadeStock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQauntidadeStock() {
        return quantidadeStock;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void adquirirStock(int quantidadeAdquirida) {

        this.quantidadeStock += quantidadeAdquirida;
    }

    public void venderProduto(int quantidade) {

        if (quantidade > this.quantidadeStock) {
            System.out.println("====================");
            System.out.println("Stock indisponivel");
        } else {
            this.quantidadeStock -= quantidade;
        }
    }

}

