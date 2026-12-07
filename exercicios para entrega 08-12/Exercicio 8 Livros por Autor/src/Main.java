
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        System.out.println("=== TODOS OS LIVROS ===");
        mostrarTodosLivros(livros);

        System.out.println("\n=== CONTAGEM DE LIVROS POR AUTOR ===");
        contarTodosAutores(livros);

        System.out.println("\n=== VALOR TOTAL DOS LIVROS ===");
        System.out.printf("Valor total: R$ %.2f%n",
                calcularValorTotal(livros));

        System.out.println("\nTotal de livros cadastrados: "
                + livros.length);
    }

    // Método para mostrar todos os livros
    static void mostrarTodosLivros(Livro[] livros) {

        for (int i = 0; i < livros.length; i++) {

            System.out.println("\nLivro " + (i + 1));
            System.out.println("Título: " + livros[i].getTitulo());
            System.out.println("Autor: " + livros[i].getAutor());

            System.out.printf("Preço: R$ %.2f%n",
                    livros[i].getPreco());
        }
    }

    // Método para contar livros de um autor
    static int contarPorAutor(Livro[] livros, String autor) {

        int contador = 0;

        for (int i = 0; i < livros.length; i++) {

            if (livros[i].getAutor().equalsIgnoreCase(autor)) {
                contador++;
            }
        }

        return contador;
    }

    // Método para contar todos os autores sem repetir
    static void contarTodosAutores(Livro[] livros) {

        for (int i = 0; i < livros.length; i++) {

            boolean jaContado = false;

            for (int j = 0; j < i; j++) {

                if (livros[i].getAutor().equalsIgnoreCase(
                        livros[j].getAutor())) {

                    jaContado = true;
                    break;
                }
            }

            if (!jaContado) {

                int quantidade = contarPorAutor(
                        livros, livros[i].getAutor());

                System.out.println(livros[i].getAutor()
                        + ": " + quantidade + " livros");
            }
        }
    }

    // Método para calcular o valor total dos livros
    static double calcularValorTotal(Livro[] livros) {

        double total = 0;

        for (int i = 0; i < livros.length; i++) {

            total += livros[i].getPreco();
        }

        return total;
    }
}
