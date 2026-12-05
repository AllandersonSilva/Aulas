public class Exercicio1MediaAlunos {
    
    public static void main(String[] args) {

        String[] alunos = {"Luiz", "Patricia", "Severino", "Jackson"};
        
         double[][] notas = {
             {9.0, 8.0},
              {6.0, 5.0},
             {7.5, 7.0},
             {9.0, 9.0}
            };  

    double[] medias = new double[4];
    for (int i = 0; i < alunos.length; i++) {

    medias[i] = (notas[i][0] + notas[i][1]) /2;
    
    
    System.out.printf("%s | media: %.2f%n",
        alunos[i], medias[i]);


    }
}

}