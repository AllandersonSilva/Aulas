public class TesteContribuintes {

    public static void main(String[] args) {

        Contribuinte[] lista = new Contribuinte[4];
        lista[0] = new PessoaFisica("Carlos", 4000.00, "123.456.789-00");
        lista[1] = new PessoaJuridica("Padaria Serrana", 20000.00,
                "12.345.678/0001-90");
        lista[2] = new PessoaFisica("Marina", 6500.00, "987.654.321-00");
        lista[3] = new PessoaJuridica("Oficina Serra Verde", 12000.00,
                "98.765.432/0001-10");

        double total = 0;
        int quantidadePJ = 0;
        Contribuinte maior = lista[0];

        for (int i = 0; i < lista.length; i++) {
            double imposto = lista[i].calcularImposto();
            total += imposto;
            if (imposto > maior.calcularImposto()) {
                maior = lista[i];
            }
            if (lista[i] instanceof PessoaJuridica) {
                quantidadePJ++;
            }
        }

        System.out.printf("Total de imposto: R$ %.2f%n", total);
        System.out.println("Maior imposto: " + maior.getNome());
        System.out.println("Pessoas jurídicas: " + quantidadePJ);
    }
}
