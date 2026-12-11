public class MainResumoContas {
    public static void main(String[] args) {
        ContaBancaria[] contas = new ContaBancaria[3];
        contas[0] = new ContaBancaria("Ana Silva", 101, 10011, 500.0);
        contas[1] = new ContaBancaria("Bruno Souza", 201, 10022, 1200.0);
        contas[2] = new ContaBancaria("Carla Dias", 102, 20011, 300.0);

        double total = 0;
        ContaBancaria maior = contas[0];
        for (int i = 0; i < contas.length; i++) {
            total += contas[i].getSaldo();
            if (contas[i].getSaldo() > maior.getSaldo()) {
                maior = contas[i];
            }
        }
        System.out.println("Total: " + total);
        System.out.println("Maior saldo: " + maior.getTitular());
    }
}

// Saída:
// Total: 2000.0
// Maior saldo: Bruno Souza
