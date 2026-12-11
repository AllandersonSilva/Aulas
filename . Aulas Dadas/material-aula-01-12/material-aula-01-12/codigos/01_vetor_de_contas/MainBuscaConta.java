public class MainBuscaConta {

    // busca linear: devolve a posição ou -1
    static int buscarPorTitular(ContaBancaria[] contas, String titular) {
        for (int i = 0; i < contas.length; i++) {
            if (contas[i].getTitular().equals(titular)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        ContaBancaria[] contas = new ContaBancaria[3];
        contas[0] = new ContaBancaria("Ana Silva", 101, 10011, 500.0);
        contas[1] = new ContaBancaria("Bruno Souza", 201, 10022, 1200.0);
        contas[2] = new ContaBancaria("Carla Dias", 102, 20011, 300.0);

        int pos = buscarPorTitular(contas, "Bruno Souza");
        System.out.println("Bruno Souza na posição: " + pos);

        pos = buscarPorTitular(contas, "Pedro Lopes");
        System.out.println("Pedro Lopes na posição: " + pos);
    }
}
