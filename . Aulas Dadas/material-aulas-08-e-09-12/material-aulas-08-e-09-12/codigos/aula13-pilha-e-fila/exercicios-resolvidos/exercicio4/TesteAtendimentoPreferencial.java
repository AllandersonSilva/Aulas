public class TesteAtendimentoPreferencial {

    public static void main(String[] args) {

        Fila normal = new Fila(10);
        Fila preferencial = new Fila(10);

        normal.enfileirar("Ana");
        normal.enfileirar("Bruno");
        normal.enfileirar("Carla");
        normal.enfileirar("Diego");
        preferencial.enfileirar("Sr. João");
        preferencial.enfileirar("Sra. Maria");

        int senha = 1;
        while (!normal.estaVazia() || !preferencial.estaVazia()) {
            if (!preferencial.estaVazia()) {
                System.out.println(senha + " - Preferencial: "
                        + preferencial.desenfileirar());
                senha++;
            }
            if (!normal.estaVazia()) {
                System.out.println(senha + " - Normal: "
                        + normal.desenfileirar());
                senha++;
            }
        }
    }
}
