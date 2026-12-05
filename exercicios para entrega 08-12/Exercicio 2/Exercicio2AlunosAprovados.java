public class Exercicio2AlunosAprovados {

    public static void main(String[] args) {

        String[] alunos = {"Luiz", "Patricia", "Severino", "Jackson"};
        
         double[][] notas = {
             {9.0, 8.0},
              {6.0, 5.0},
             {7.5, 7.0},
             {9.0, 9.0}
            };  

    double[] medias = new double[4];

    System.out.println("Aprovados:");

    for (int i = 0; i < alunos.length; i++) {
    medias[i] = (notas[i][0] + notas[i][1]) /2;

    if (medias[i] >=7.0){
        System.out.println(alunos[i]);
    }

    }
}
}
