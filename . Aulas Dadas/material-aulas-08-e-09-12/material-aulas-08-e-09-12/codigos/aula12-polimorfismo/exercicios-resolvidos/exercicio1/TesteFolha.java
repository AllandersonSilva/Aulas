public class TesteFolha {

    public static void main(String[] args) {

        Funcionario[] equipe = new Funcionario[3];
        equipe[0] = new Funcionario("Rita", "333.444.555-66", 3000.00);
        equipe[1] = new Gerente("Marcos", "111.222.333-44",
                5000.00, "Financeiro");
        equipe[2] = new Assistente("Julia", "555.666.777-88",
                2500.00, 300.00);

        for (int i = 0; i < equipe.length; i++) {
            equipe[i].aumentarSalario();
        }

        System.out.println("=== Folha após o reajuste ===");
        for (int i = 0; i < equipe.length; i++) {
            System.out.println(equipe[i]);
        }
    }
}
