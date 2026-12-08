
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] numeros = {42, 7, 19, 3, 25};

        System.out.println("Vetor antes da ordenação:");
        System.out.println(Arrays.toString(numeros));

        // Bubble Sort
        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int auxiliar = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = auxiliar;

                }
            }
        }

        System.out.println("\nVetor depois da ordenação:");
        System.out.println(Arrays.toString(numeros));
    }
}
