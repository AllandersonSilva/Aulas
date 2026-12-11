public class SomaVetor {

    public static int somarVetor(int[] vetor, int indice) {

        if (indice == vetor.length) {
            return 0;
        }

        return vetor [indice] + somarVetor(vetor, indice + 1);
    }
     public static void main(String[] args) {
        int[] vetor = {21, 28, 19, 18, 20, 2};
        System.out.println("Soma do vetor: " + somarVetor (vetor , 0));

     }
}