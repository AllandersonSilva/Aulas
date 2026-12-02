package Produto;



public class MainProduto {

    public static void main(String[] args) {

        Produto produto1 = new Produto("Notebook", 3500.00, 10);

        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preço: R$ " + produto1.getPreco());
        System.out.println("Quantidade: " + produto1.getQuantidade());

        double valorTotal = produto1.getPreco() * produto1.getQuantidade();

        System.out.printf("Valor total do estoque: R$ %.2f%n", valorTotal);
    }
}