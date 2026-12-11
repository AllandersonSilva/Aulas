package exemplo1;

public class ContaCorrente extends ContaBancaria {

    private double limite;
    private double tarifa;

    public ContaCorrente(String titular, int agencia, int conta,
            double depositoInicial, double limite, double tarifa) {
        super(titular, agencia, conta, depositoInicial);
        this.limite = limite;
        this.tarifa = tarifa;
    }

    public double getLimite() {
        return limite;
    }

    public double getTarifa() {
        return tarifa;
    }
}
