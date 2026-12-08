public class Main {

    public static void main(String[] args) {

        ContaBancaria[] contas = {
            new ContaBancaria("José Almeira", 500.0),
            new ContaBancaria("Francisca Lima", 1200.0),
            new ContaBancaria("Raimundo Costa", 400.0),
            new ContaBancaria("Valeria Nunes", 250.0)
        };

        // Aplicar bônus nas contas com saldo menor que 500
        for (ContaBancaria conta : contas) {

            if (conta.getSaldo() < 500.0) {
                conta.depositar(100.0);
            }
        }

        // Exibir titular e saldo de todas as contas
        System.out.println("=== Contas Bancárias ===");

        for (ContaBancaria conta : contas) {

            System.out.printf(
                "Titular: %s | Saldo: R$ %.2f%n",
                conta.getTitular(),
                conta.getSaldo()
            );
        }
    }
}