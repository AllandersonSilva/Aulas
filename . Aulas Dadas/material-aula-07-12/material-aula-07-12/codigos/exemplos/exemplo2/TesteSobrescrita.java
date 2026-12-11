package exemplo2;

public class TesteSobrescrita {

    public static void main(String[] args) {

        ContaBancaria comum = new ContaBancaria("Carla Dias", 102, 20011,
                500.0);
        ContaCorrente cc = new ContaCorrente("Ana Silva", 101, 10011,
                500.0, 300.0, 12.50);
        ContaPoupanca cp = new ContaPoupanca("Bruno Souza", 201, 10022,
                1000.0, 0.005);

        System.out.println("Conta comum: saque de R$ 700,00");
        comum.sacar(700.0);
        System.out.println("Saldo: " + comum.getSaldo());

        System.out.println("Conta corrente: saque de R$ 700,00");
        cc.sacar(700.0);
        System.out.println("Saldo: " + cc.getSaldo());

        cp.renderJuros();

        comum.cobrarTarifa();
        cc.cobrarTarifa();
        cp.cobrarTarifa();

        System.out.println();
        System.out.println(comum);
        System.out.println(cc);
        System.out.println(cp);
    }
}
