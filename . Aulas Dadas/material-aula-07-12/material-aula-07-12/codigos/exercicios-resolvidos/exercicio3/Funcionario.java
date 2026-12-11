public class Funcionario {

    private String nome;
    private String cpf;
    protected double salario;

    public Funcionario(String nome, String cpf, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }

    public void aumentarSalario() {
        salario += salario * 0.02;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Salário: R$ "
                + String.format("%.2f", salario);
    }
}
