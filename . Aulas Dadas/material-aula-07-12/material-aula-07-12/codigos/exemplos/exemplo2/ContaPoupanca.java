package exemplo2;

public class ContaPoupanca extends ContaBancaria {

    private double taxaRendimento;

    public ContaPoupanca(String titular, int agencia, int conta,
            double depositoInicial, double taxaRendimento) {
        super(titular, agencia, conta, depositoInicial);
        this.taxaRendimento = taxaRendimento;
    }

    public void renderJuros() {
        saldo += saldo * taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    @Override
    public String toString() {
        return super.toString() + " | Rendimento: "
                + String.format("%.1f", taxaRendimento * 100) + "% ao mês";
    }
}
