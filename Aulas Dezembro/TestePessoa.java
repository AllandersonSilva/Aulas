public class TestePessoa {

    public static void main(String[] args) {

        // Criando um objeto Pessoa
        Pessoa pessoa1 = new Pessoa("João", 25);

        // Exibindo os dados
        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.idade());
        System.out.println("Altura: " + pessoa1.getAltura());
    }
}