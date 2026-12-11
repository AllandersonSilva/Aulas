package exemplo1;

public class ContaBancaria {

    // atributos privados
    private String titular;
    private int agencia;
    private int conta;
    private double saldo;

    // construtor 1: abertura sem depósito
    public ContaBancaria(String titular, int agencia, int conta) {
        this.titular = titular;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = 0.0;
    }

    // construtor 2: abertura com depósito inicial
    public ContaBancaria(String titular, int agencia, int conta,
            double depositoInicial) {
        this(titular, agencia, conta);
        depositar(depositoInicial);
    }

    public String getTitular() {
        return titular;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getConta() {
        return conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String titular) {
        if (titular.isBlank()) {
            System.out.println("Titular inválido.");
            return;
        }
        this.titular = titular;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
    }
}
