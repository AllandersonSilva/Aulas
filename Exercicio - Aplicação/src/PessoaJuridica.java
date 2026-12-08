public class PessoaJuridica extends Contribuinte {

    private String cnpj;

    public PessoaJuridica(String nome, String cnpj, double rendimento) {
        super(nome, rendimento);
        this.cnpj = cnpj;
    }

    @Override
    public double calcularImposto() {
        return rendimento * 0.15;
    }

    @Override
    public String toString() {
        return super.toString() + "PessoaJuridica [cnpj=" + cnpj + "]" ;
    }
 
}