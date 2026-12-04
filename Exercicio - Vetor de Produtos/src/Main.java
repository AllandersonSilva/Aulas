
public class Main {

    // Buscar produto pelo nome
    public static int buscarPorNome(Produto[] produtos, String nome) {

        for (int i = 0; i < produtos.length; i++) {

            if (produtos[i].nome.equalsIgnoreCase(nome)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        // Criar vetor com 4 produtos
        Produto[] produtos = new Produto[4];

        // Produto 1
        produtos[0] = new Produto();
        produtos[0].nome = "Caneta";
        produtos[0].preco = 2.50;
        produtos[0].quantidade = 40;

        // Produto 2
        produtos[1] = new Produto();
        produtos[1].nome = "Caderno";
        produtos[1].preco = 18.90;
        produtos[1].quantidade = 7;

        // Produto 3
        produtos[2] = new Produto();
        produtos[2].nome = "Borracha";
        produtos[2].preco = 1.20;
        produtos[2].quantidade = 15;

        // Produto 4
        produtos[3] = new Produto();
        produtos[3].nome = "Lápis";
        produtos[3].preco = 1.50;
        produtos[3].quantidade = 30;

        // Exibir todos os produtos
        System.out.println("=== LISTA DE PRODUTOS ===");

        for (int i = 0; i < produtos.length; i++) {
            produtos[i].exibir();
        }

        // Calcular valor total do estoque
        double totalEstoque = 0;

        for (int i = 0; i < produtos.length; i++) {
            totalEstoque += produtos[i].calcularValorTotal();
        }

        System.out.printf("Valor total do estoque: R$ %.2f%n",
                totalEstoque);

        // Identificar produto com menor quantidade
        Produto menorQuantidade = produtos[0];

        for (int i = 1; i < produtos.length; i++) {

            if (produtos[i].quantidade < menorQuantidade.quantidade) {
                menorQuantidade = produtos[i];
            }
        }

        System.out.println("\n=== MENOR QUANTIDADE ===");
        menorQuantidade.exibir();

        // Buscar produto pelo nome
        String nomeBusca = "Régua";

        int posicao = buscarPorNome(produtos, nomeBusca);

        System.out.println("=== BUSCAR PRODUTO ===");

        if (posicao != -1) {
            System.out.println("Produto encontrado!");
            System.out.println("Posição no vetor: " + posicao);
            produtos[posicao].exibir();

        } else {
            System.out.println("Produto " + nomeBusca + " não temos em estoque!");
        }
    }
}
