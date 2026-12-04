public class OrdenarNotas {
    public static void main(String[] args) throws Exception {

        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};

        System.out.println("ordem anterior: ");
        for (double nota : notas) {
            System.out.print(nota + "| ");
        }
        System.out.println();

        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        System.out.println("Crescente:");

        for (double nota : notas) {
            System.out.print(nota + " | ");
        }
        System.out.println();
        System.out.println("Decrescente: ");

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
