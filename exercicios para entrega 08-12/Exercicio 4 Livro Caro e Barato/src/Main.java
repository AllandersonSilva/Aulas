
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.90),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        Livro maisCaro = livros[0];
        Livro maisBarato = livros[0];

        for (int i = 1; i < livros.length; i++) {

            if (livros[i].getPreco() > maisCaro.getPreco()) {
                maisCaro = livros[i];
            }

            if (livros[i].getPreco() < maisBarato.getPreco()) {
                maisBarato = livros[i];
            }
        }

        System.out.printf("Mais caro: %s (R$ %.2f)%n",
                maisCaro.getTitulo(), maisCaro.getPreco());

        System.out.printf("Mais barato: %s (R$ %.2f)%n",
                maisBarato.getTitulo(), maisBarato.getPreco());
    }
}
