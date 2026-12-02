package Produto;

public class MainProduto1 {

    public static void main(String[] args) {

        // Criando um objeto Produto
        Produto produto1 = new Produto(null, 0, 0);

        // Exibindo os dados do produto
        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preço: R$ " + produto1.getPreco());
        System.out.println("Quantidade: " + produto1.getQuantidade());

        // Calculando o valor total do estoque
        double valorTotal = produto1.getPreco() * produto1.getQuantidade();

        System.out.printf("Valor total do estoque: R$ %.2f%n", valorTotal);
    }
}