package exemplo2;

public class ContaCorrente extends ContaBancaria {

    private double limite;
    private double tarifa;

    public ContaCorrente(String titular, int agencia, int conta,
            double depositoInicial, double limite, double tarifa) {
        super(titular, agencia, conta, depositoInicial);
        this.limite = limite;
        this.tarifa = tarifa;
    }

    // cheque especial: permite sacar até saldo + limite
    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (valor > saldo + limite) {
            System.out.println("Saldo insuficiente, mesmo com o limite.");
            return;
        }
        saldo -= valor;
    }

    @Override
    public double calcularTarifa() {
        return tarifa;
    }

    public double getLimite() {
        return limite;
    }

    @Override
    public String toString() {
        return super.toString() + " | Limite: R$ "
                + String.format("%.2f", limite);
    }
}
