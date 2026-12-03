
public class Produto {

    String nome;
    double preco;
    int quantidade;

    // Exibir os dados do produto
    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.printf("Preço: R$ %2.2f%n", preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("----------------------");
    }

    // Calcular valor total do produto
    public double calcularValorTotal() {
        return preco * quantidade;
    }
}
