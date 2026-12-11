package pessoa;

public class Pessoa {

    //atributos
    private String nome;
    private int idade;
    private String email;  

    //construtores
    //construtor 1 - todos os atributos
    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    //construtor 2 - nome e idade apenas
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "não informado";
    }

    //construtor 3
    public Pessoa(String nome) {
        this.nome = nome;
        this.idade = 0;
        this.email = "não informado";
    }

    public void exibir(){
        System.out.println("nome: " + nome);
        System.out.println("idade: " + idade);
        System.out.println("email: " + email);
        System.out.println("");
    }

    static void apresentar(String nome){
        System.out.println("Boa noite, eu sou "+ nome);

    }
    
    
    static void apresentar(String nome, int idade, String email){
        System.out.println("Olá, meu nome é " + nome + "." + "Tenho " + idade + " anos. ");
        System.out.println("Meu email para contato é : " + email + ".");
    }

    
    

    
    

}
