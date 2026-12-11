public class TesteAumento {

    public static void main(String[] args) {

        Gerente[] gerentes = new Gerente[2];
        gerentes[0] = new Gerente("Marcos", "111.222.333-44",
                5000.00, "Financeiro");
        gerentes[1] = new Gerente("Paula", "222.333.444-55",
                6000.00, "Vendas");

        Assistente assistente = new Assistente("Julia", "555.666.777-88",
                2500.00, 300.00);

        System.out.println("=== Antes do aumento ===");
        for (int i = 0; i < gerentes.length; i++) {
            System.out.println(gerentes[i]);
        }
        System.out.println(assistente);

        for (int i = 0; i < gerentes.length; i++) {
            gerentes[i].aumentarSalario();
        }
        assistente.aumentarSalario();

        System.out.println("=== Depois do aumento ===");
        for (int i = 0; i < gerentes.length; i++) {
            System.out.println(gerentes[i]);
        }
        System.out.println(assistente);
    }
}
