public class ContagemRegressiva{
    public static void contar(int n) {
        if (n <=0) {
            System.out.println("Fim!");
        } else {
            System.out.println(n);
            contar(n - 1);
        }
}

public static void main(String[] args) {
        contar(3);

    }
}
