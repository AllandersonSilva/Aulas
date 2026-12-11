package exemplo1;

public class TesteHeranca {

        public static void main(String[] args) {

                ContaCorrente cc = new ContaCorrente("Ana Silva", 101, 10011,
                                500.0, 300.0, 12.50);
                ContaPoupanca cp = new ContaPoupanca("Bruno Souza", 201, 10022,
                                1000.0, 0.005);

                // métodos herdados de ContaBancaria
                cc.depositar(200.0);
                cc.sacar(100.0);

                // método exclusivo de ContaPoupanca
                cp.renderJuros();

                System.out.println("=== Conta Corrente ===");
                System.out.println(cc.getTitular() + " | " + cc.getAgencia()
                                + " | " + cc.getConta() + " | Saldo: " + cc.getSaldo());
                System.out.println("Limite: " + cc.getLimite()
                                + " | Tarifa: " + cc.getTarifa());

                System.out.println("=== Conta Poupança ===");
                System.out.println(cp.getTitular() + " | " + cp.getAgencia()
                                + " | " + cp.getConta() + " | Saldo: " + cp.getSaldo());
                System.out.println("Taxa de rendimento: " + cp.getTaxaRendimento());
        }
}
