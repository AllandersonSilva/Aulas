package ContaBancaria;


    public class ContaBancaria {

    //atributos
    private String titular;
    private int numeroAgencia;
    private int numeroConta;
    private double saldo;
    

    //construtor
    public ContaBancaria(String titular, int numeroAgencia, int numeroConta){

        this.titular = titular;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.saldo = 0.0;        
    }

    //métodos

    public String getTitular() {
        return titular;
    }

    public int getNumeroAgencia() {
        return numeroAgencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setTitular(String titular){
        if(titular.isBlank()){
            System.out.println("Nome do Titular inválido.");
            return;

        }
        this.titular = titular;
    }   

    public void depositar(double valor){
        if(valor <= 0){
            System.out.println("Valor inválido para depósito.");
            return;
        }
        saldo += valor;
    }
    

    public void sacar(double valor){
        if(valor <=0){
            System.out.println("Valor inválido para saque.");
            return;
        }
        if(valor > saldo){
            System.out.println("Saldo insuficiente para saque.");
            return;
        }
        saldo -= valor;

    }    

}




