public class Pessoa {

    // atributos privados
    private String nome;
    private int idade;
    /**
     *
     */
    private String email;

    public Pessoa(int idade) {
        this.idade = idade;
    }

    public String getEmail1() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // construtor completo: inicializa todos os atributos
    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    // somente o nome: idade e e-mail recebem valores padrão
    public Pessoa(String nome) {
        this.nome = nome;
        this.idade = 0;
        this.email = "não informado";
    }

    // nome e idade: o e-mail recebe valor padrão
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "não informado";
    }

    public void exibir() {
        System.out.println(nome + " | " + idade + " anos | " + email);
    }

    // método sobrecarregado: versão 1
    public void apresentar() {
        System.out.println("Olá, eu sou " + nome + ".");
    }

    // método sobrecarregado: versão 2
    public void apresentar(String saudacao) {
        System.out.println(saudacao + ", eu sou " + nome + ".");
    }

    public String getNome1() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNome'");
    }

    public String getAltura() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAltura'");
    }

    public String getNome() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNome'");
    }

    public String idade() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'idade'");
    }
}
