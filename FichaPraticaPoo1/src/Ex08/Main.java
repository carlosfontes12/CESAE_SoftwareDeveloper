package Ex08;

public class Main {

    public static void main(String[] args) {

        Produto banana = new Produto("Banana", 6.56);
        Produto castanha = new Produto("Castanhas", 9.56);
        Produto laranja = new Produto("Laranjas", 2.56);

        banana.adquirirStock(10);
        castanha.adquirirStock(2);
        laranja.adquirirStock(50);

        // apresentar sotcks a usar o get
        System.out.println("-+-+-+-+-+-+- Stocks -+-+-+-+-+-+-");
        System.out.println("bananas: " + banana.getQauntidadeStock());
        System.out.println("castanhas: " + castanha.getQauntidadeStock());
        System.out.println("laranjas: " + laranja.getQauntidadeStock());

        //atualizar o stock
        banana.venderProduto(20);
        castanha.venderProduto(12);
        laranja.venderProduto(1);

        // apresentaçao do novo stock
        System.out.println("-+-+-+-+-+-+- Stocks -+-+-+-+-+-+-");
        System.out.println("bananas: " + banana.getQauntidadeStock());
        System.out.println("castanhas: " + castanha.getQauntidadeStock());
        System.out.println("laranjas: " + laranja.getQauntidadeStock());

        System.out.println("Antes: "+ castanha.getPreco()+"€");
        // alterar o preço
        castanha.setPreco(4.5);
        System.out.println("Agora: "+ castanha.getPreco()+"€");
    }


}
