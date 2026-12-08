public class Contribuinte {

    protected String nome;
    protected double rendimento;

    public Contribuinte(String nome, double rendimento) {
        this.nome = nome;
        this.rendimento = rendimento;
    }

    public double calcularImposto() {
        return 0;
    }

    
    @Override
    public String toString() {
        return "Contribuinte [nome=" + nome + ", rendimento=" + rendimento + "]";
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Rendimento: R$ %.2f%n", rendimento);
        System.out.printf("Imposto: R$ %.2f%n", calcularImposto());
    }
}