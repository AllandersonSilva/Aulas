public class ExercicioFuncionario {

    public static void main(String[] args) {

        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        // Guardar salarios originais
        double[] salariosAntes = new double[funcionarios.length];

        for (int i = 0; i < funcionarios.length; i++) {
            salariosAntes[i] = funcionarios[i].salario;
        }

        // Aplicar aumentos
        funcionarios[0].aumentarSalario(40);

        for (int i = 1; i < funcionarios.length; i++) {
            funcionarios[i].aumentarSalario(10);
        }

        // Exibir salarios
        System.out.println("RELATORIO DE SALARIOS");
        System.out.println("-----------------------------");

        for (int i = 0; i < funcionarios.length; i++) {

            System.out.println("Funcionario: " + funcionarios[i].nome);

            System.out.printf("Salario antes: R$ %.2f%n",
                    salariosAntes[i]);

            System.out.printf("Salario depois: R$ %.2f%n",
                    funcionarios[i].salario);

            System.out.println("-----------------------------");
        }
    }
}