public class Gerente extends Funcionario {

    private String setor;

    public Gerente(String nome, String cpf, double salario, String setor) {
        super(nome, cpf, salario);
        this.setor = setor;
    }

    @Override
    public void aumentarSalario() {
        super.aumentarSalario();
        salario += 200.00;
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public String toString() {
        return super.toString() + " | Setor: " + setor;
    }
}
