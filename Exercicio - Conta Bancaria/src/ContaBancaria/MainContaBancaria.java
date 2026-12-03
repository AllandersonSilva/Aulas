package ContaBancaria;


import java.util.Scanner;

public class MainContaBancaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o nome do titular: ");
        String titular = sc.nextLine();

        System.out.print("Digite o número da agência: ");
        int agencia = sc.nextInt();

        System.out.print("Digite o número da conta: ");
        int conta = sc.nextInt();

        // Criando o objeto
        ContaBancaria minhaConta = new ContaBancaria(
            titular, agencia, conta
        );

        // Exibindo dados da conta
        System.out.println("\n--- DADOS DA CONTA ---");
        System.out.println("Titular: " + minhaConta.getTitular());
        System.out.println("Agência: " + minhaConta.getNumeroAgencia());
        System.out.println("Conta: " + minhaConta.getNumeroConta());
        System.out.println("Saldo: R$ " + minhaConta.getSaldo());

        // Realizando depósito
        System.out.print("\nDigite o valor para depósito: ");
        double deposito = sc.nextDouble();

        minhaConta.depositar(deposito);

        // Exibindo saldo atualizado
        System.out.printf("Saldo após depósito: R$ %.2f%n",
                minhaConta.getSaldo());

        // Realizando saque
        System.out.print("\nDigite o valor para saque: ");
        double saque = sc.nextDouble();

        minhaConta.sacar(saque);

        // Exibindo saldo final
        System.out.printf("Saldo final: R$ %.2f%n",
                minhaConta.getSaldo());

        sc.close();
    }
}
