package produto;

public class Main {

    // Busca linear pelo nome do produto
    static int buscarPorNome(Produto[] produtos, String nome) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // Vetor com 4 produtos (construtor com quantidade)
        Produto[] produtos = new Produto[4];

        produtos[0] = new Produto("Caneta", 2.50, 40);
        produtos[1] = new Produto("Caderno", 18.90, 7);
        produtos[2] = new Produto("Borracha", 1.20, 15);
        produtos[3] = new Produto("Lápis", 1.50, 30);

        double total = 0;
        Produto menor = produtos[0];
        Produto maiorValor = produtos[0];

        for (int i = 0; i < produtos.length; i++) {
            // Exibir cada produto
            produtos[i].exibir();

            // Acumular o valor total do estoque
            total += produtos[i].calcularValorTotal();

            // Produto com menor quantidade
            if (produtos[i].getQuantidade() < menor.getQuantidade()) {
                menor = produtos[i];
            }

            // Desafio: produto com o maior valor em estoque
            if (produtos[i].calcularValorTotal() > maiorValor.calcularValorTotal()) {
                maiorValor = produtos[i];
            }
        }

        System.out.printf("Valor total em estoque: R$ %.2f%n", total);
        System.out.println("Menor estoque: " + menor.getNome());

        int posicao = buscarPorNome(produtos, "Borracha");
        System.out.println("Borracha na posição: " + posicao);

        posicao = buscarPorNome(produtos, "Régua");
        System.out.println("Régua na posição: " + posicao);

        System.out.printf("Maior valor em estoque: %s (R$ %.2f)%n",
                maiorValor.getNome(), maiorValor.calcularValorTotal());
    }
}
