public class PessoaFisica extends Contribuinte {

    private String cpf;

    public PessoaFisica(String nome, String cpf, double rendimento) {
        super(nome, rendimento);
        this.cpf = cpf;
    }

    @Override
    public double calcularImposto() {
        return rendimento * 0.12;
    }

    @Override
    public String toString() {
        return super.toString() + "PessoaFisica [cpf=" + cpf + "]" ;
    }


    }