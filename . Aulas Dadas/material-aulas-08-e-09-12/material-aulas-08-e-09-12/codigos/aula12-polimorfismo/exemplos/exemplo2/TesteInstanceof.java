public class TesteInstanceof {

    // parâmetro polimórfico: aceita qualquer tipo de conta
    public static void processarSaque(ContaBancaria conta, double valor) {
        System.out.printf("%s: saque de R$ %.2f%n",
                conta.getTitular(), valor);
        conta.sacar(valor);
    }

    public static int aplicarRendimentos(ContaBancaria[] contas) {
        int atualizadas = 0;
        for (int i = 0; i < contas.length; i++) {
            if (contas[i] instanceof ContaPoupanca) {
                ContaPoupanca poupanca = (ContaPoupanca) contas[i];
                poupanca.renderJuros();
                atualizadas++;
            }
        }
        return atualizadas;
    }

    public static void main(String[] args) {

        ContaBancaria[] contas = new ContaBancaria[4];
        contas[0] = new ContaCorrente("Ana Silva", 101, 10011,
                500.0, 300.0, 12.50);
        contas[1] = new ContaPoupanca("Bruno Souza", 201, 10022,
                1000.0, 0.005);
        contas[2] = new ContaPoupanca("Diana Lima", 202, 10033,
                2000.0, 0.005);
        contas[3] = new ContaBancaria("Carla Dias", 102, 20011, 500.0);

        processarSaque(contas[0], 900.0);
        processarSaque(contas[3], 200.0);

        int quantidade = aplicarRendimentos(contas);
        System.out.println("Poupanças atualizadas: " + quantidade);

        for (int i = 0; i < contas.length; i++) {
            System.out.println(contas[i]);
        }
    }
}
