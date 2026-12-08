public class TesteImposto {

    public static void main(String[] args) {

        PessoaFisica pessoa1 = new PessoaFisica(
            "José Allanderson",
            "123.456.789-00",
            5000.00
        );

        PessoaJuridica pessoa2 = new PessoaJuridica(
            "Blaze Games",
            "12.345.678/0001-00",
            20000.00
        );

        System.out.println(pessoa1.toString());
        System.out.printf("Imposto a pagar: R$ %.2f%n", pessoa1.calcularImposto());

        System.out.println(pessoa2.toString());
        System.out.printf("Imposto a pagar: R$ %.2f%n", pessoa2.calcularImposto());

    }
}