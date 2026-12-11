public class Assistente extends Funcionario {

    private double adicional;

    public Assistente(String nome, String cpf,
                      double salario, double adicional) {
        super(nome, cpf, salario);
        this.adicional = adicional;
    }

    public double getSalarioTotal() {
        return salario + adicional;
    }

    public double getAdicional() {
        return adicional;
    }

    @Override
    public String toString() {
        return super.toString() + " | Total com adicional: R$ "
                + String.format("%.2f", getSalarioTotal());
    }
}
