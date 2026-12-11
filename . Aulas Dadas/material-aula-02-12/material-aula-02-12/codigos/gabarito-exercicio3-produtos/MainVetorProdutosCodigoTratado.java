public class MainVetorProdutosCodigoTratado {

    // 5. busca linear pelo nome do produto
    static int buscarPorNome(Produto[] produtos, String nome) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        // 1. vetor com 4 produtos (construtor com quantidade)
        Produto[] produtos = new Produto[4];
        produtos[0] = new Produto("Caneta", 2.50, 40);
        produtos[1] = new Produto("Caderno", 18.90, 7);
        produtos[2] = new Produto("Borracha", 1.20, 15);
        produtos[3] = new Produto("Lápis", 1.50, 30);

        double total = 0;
        Produto menor = produtos[0];
        Produto maiorValor = produtos[0]; // desafio

        for (int i = 0; i < produtos.length; i++) {
            // 2. exibir cada produto
            produtos[i].exibir();

            // 3. acumular o valor total do estoque
            total += produtos[i].calcularValorTotal();

            // 4. produto com a menor quantidade
            if (produtos[i].getQuantidade() < menor.getQuantidade()) {
                menor = produtos[i];
            }

            // desafio: produto com o maior valor em estoque
            if (produtos[i].calcularValorTotal() > maiorValor.calcularValorTotal()) {
                maiorValor = produtos[i];
            }
        }

        System.out.printf("Valor total do estoque: R$ %.2f%n", total);
        System.out.println("Menor estoque: " + menor.getNome());

        int pos = buscarPorNome(produtos, "Borracha");
        System.out.println("Borracha na posição: " + pos);

        // -1 significa que a busca não encontrou o produto
        pos = buscarPorNome(produtos, "Régua");
        if (pos == -1) {
            System.out.println("Régua: não encontrado");
        } else {
            System.out.println("Régua na posição: " + pos);
        }

        System.out.printf("Maior valor em estoque: %s (R$ %.2f)%n",
                maiorValor.getNome(), maiorValor.calcularValorTotal());
    }
}

// Saída:
// Caneta | R$ 2,50 | 40 un.
// Caderno | R$ 18,90 | 7 un.
// Borracha | R$ 1,20 | 15 un.
// Lápis | R$ 1,50 | 30 un.
// Valor total do estoque: R$ 295,30
// Menor estoque: Caderno
// Borracha na posição: 2
// Régua: não encontrado
// Maior valor em estoque: Caderno (R$ 132,30)
