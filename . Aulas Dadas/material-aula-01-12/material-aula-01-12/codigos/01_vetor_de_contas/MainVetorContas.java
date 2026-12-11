public class MainVetorContas {
    public static void main(String[] args) {
        ContaBancaria[] contas = new ContaBancaria[3];

        contas[0] = new ContaBancaria("Ana Silva", 101, 10011, 500.0);
        contas[1] = new ContaBancaria("Bruno Souza", 201, 10022, 1200.0);
        contas[2] = new ContaBancaria("Carla Dias", 102, 20011, 300.0);

        for (int i = 0; i < contas.length; i++) {
            ContaBancaria c = contas[i];
            System.out.println(i + " | " + c.getTitular() + " | " + c.getSaldo());
        }
    }
}

// Saída:
// 0 | Ana Silva | 500.0
// 1 | Bruno Souza | 1200.0
// 2 | Carla Dias | 300.0
