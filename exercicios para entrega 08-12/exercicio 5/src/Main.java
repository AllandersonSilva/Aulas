
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        LivroAcima50[] livros = {
            new LivroAcima50("Java Básico", "Carlos Silva", 99.90),
            new LivroAcima50("Lógica de Programação", "João Souza", 89.90),
            new LivroAcima50("Algoritmos", "Maria Santos", 79.90),
            new LivroAcima50("Estrutura de Dados", "Pedro Lima", 109.90),
            new LivroAcima50("Java Avançado", "Ana Costa", 107.60)
        };

        System.out.println("Livros com preço acima de R$ 50,00");
        System.out.println("----------------------------------");

        for (int i = 0; i < livros.length; i++) {

            if (livros[i].getPreco() > 50.00) {

                System.out.println("Título: " + livros[i].getTitulo());
                System.out.println("Autor: " + livros[i].getAutor());

                System.out.printf("Preço: R$ %.2f%n",
                        livros[i].getPreco());

                System.out.println();
            }
        }
    }
}
