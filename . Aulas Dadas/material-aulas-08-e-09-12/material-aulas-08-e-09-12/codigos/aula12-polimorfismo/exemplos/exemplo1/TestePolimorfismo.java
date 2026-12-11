public class TestePolimorfismo {

    public static void main(String[] args) {

        ContaBancaria[] contas = new ContaBancaria[3];
        contas[0] = new ContaBancaria("Carla Dias", 102, 20011, 500.0);
        contas[1] = new ContaCorrente("Ana Silva", 101, 10011,
                500.0, 300.0, 12.50);
        contas[2] = new ContaPoupanca("Bruno Souza", 201, 10022,
                1000.0, 0.005);

        double valorSaque = 700.0;
        for (int i = 0; i < contas.length; i++) {
            System.out.printf("%s: saque de R$ %.2f%n",
                    contas[i].getTitular(), valorSaque);
            contas[i].sacar(valorSaque);
            System.out.printf("Saldo: R$ %.2f%n", contas[i].getSaldo());
        }

        System.out.println();
        double total = 0;
        for (int i = 0; i < contas.length; i++) {
            contas[i].cobrarTarifa();
            System.out.println(contas[i]);
            total += contas[i].getSaldo();
        }
        System.out.printf("Total em contas: R$ %.2f%n", total);
    }
}
