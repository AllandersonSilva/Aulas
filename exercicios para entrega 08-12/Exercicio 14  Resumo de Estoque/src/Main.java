
public class Main {

    public static void main(String[] args) {

        Produto[] produtos = {
            new Produto("Notebook", 18),
            new Produto("Mouse", 25),
            new Produto("Teclado", 15),
            new Produto("Monitor", 34)
        };

        int total = 0;
        Produto maiorEstoque = produtos[0];

        // Um único laço para calcular o total
        // e encontrar o produto com maior estoque
        for (int i = 0; i < produtos.length; i++) {

            total += produtos[i].getQuantidade();

            if (produtos[i].getQuantidade() >
                maiorEstoque.getQuantidade()) {

                maiorEstoque = produtos[i];
            }
        }

        // Calcula a média após o laço
        double media = (double) total / produtos.length;

        // Exibe os resultados
        System.out.println("Total de unidades em estoque: " + total);

        System.out.println("Média de unidades por produto: " + media);

        System.out.println("Produto com maior estoque: "
                + maiorEstoque.getNome());

        System.out.println("Quantidade em estoque: "
                + maiorEstoque.getQuantidade());
    }
}
