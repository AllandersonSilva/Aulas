
public class Main {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
            "Carlos",
            "456.789.123-00",
            3000.00
        );

        Gerente gerente = new Gerente(
            "João",
            "123.456.789-00",
            5000.00,
            "Financeiro"
        );

        Assistente assistente = new Assistente(
            "Maria",
            "987.654.321-00",
            2500.00,
            500.00
        );

        System.out.println("=== DADOS DO FUNCIONÁRIO ===");
        funcionario.exibirDados();

        System.out.println();

        System.out.println("=== DADOS DO GERENTE ===");
        gerente.exibirDados();

        System.out.println("setor: Financeiro");

        System.out.println("=== DADOS DO ASSISTENTE ===");
        assistente.exibirDados();

        System.out.println("Adicional: R$ " + assistente.getAdicional());

        System.out.println("Salário total: R$ " +
            (2500.00 + assistente.getAdicional()));
    }
}
