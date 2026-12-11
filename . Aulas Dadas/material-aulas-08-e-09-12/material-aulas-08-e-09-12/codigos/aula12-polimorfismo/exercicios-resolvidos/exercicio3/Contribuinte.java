public class Contribuinte {

    private String nome;
    protected double rendimentos;

    public Contribuinte(String nome, double rendimentos) {
        this.nome = nome;
        this.rendimentos = rendimentos;
    }

    public double calcularImposto() {
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Rendimentos: R$ "
                + String.format("%.2f", rendimentos);
    }
}
