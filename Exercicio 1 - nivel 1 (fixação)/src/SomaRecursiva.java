public class SomaRecursiva {

    public static int soma(int n) {

        if (n == 0) {
            return 0;
        }

        return n + soma(n - 1);
    }
     public static void main(String[] args) {
        System.out.println("Soma (5): " + soma(5));
        System.out.println("Soma (10): " + soma(10));
    }
}