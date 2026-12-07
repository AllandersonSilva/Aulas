import java.util.Scanner;

public class Exercicio1MediaAlunos {

    static int buscarAluno(Aluno[] alunos, String nomeBusca) {

        for (int i = 0; i < alunos.length; i++) {

            if (alunos[i].nome.equals(nomeBusca)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Aluno[] alunos = {
            new Aluno("Luiz", 9.0, 8.0),
            new Aluno("Patricia", 6.0, 5.0),
            new Aluno("Severino", 7.5, 7.0),
            new Aluno("Jackson", 9.0, 9.0)
        };

        for (int i = 0; i < 2; i++) {

            System.out.print("Digite o nome do aluno: ");
            String nomeBusca = sc.nextLine();

            int posicao = buscarAluno(alunos, nomeBusca);

            if (posicao != -1) {

                System.out.printf("%s | Media: %.2f%n",
                        alunos[posicao].nome,
                        alunos[posicao].calcularMedia());

            } else {
                System.out.println("Aluno nao encontrado");
            }
        }

        sc.close();
    }
}