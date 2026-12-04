public class MetodoProfessor {
    public static void exibir(String rotulo, double[] notas) {

        System.out.println(rotulo);
        for (int i = 0; i < notas.length; i++) {
            System.out.print(" | " + notas[i]);
        }
        System.out.println();
    }
     public static void main(String[] args) throws Exception {

        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};
        exibir("ordem anterior: ", notas);

        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        System.out.println("Ordem crescente:");

        for (double nota : notas) {
            System.out.print(nota + " | ");
        }
        System.out.println();
        System.out.println("Ordem decrescente: ");

        
        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] < notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }

        for (double nota : notas) {
            System.out.print(nota - 1 + 1 + " | ");
        }
    }
}
