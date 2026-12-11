package exemplo1;

public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, int agencia, int conta,
            double depositoInicial, double taxaRendimento) {
        super(titular, agencia, conta, depositoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {
        double rendimento = getSaldo() * taxaRendimento;
        depositar(rendimento);
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }
}
