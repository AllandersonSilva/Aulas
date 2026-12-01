public class TestePessoa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Marina");
        Pessoa p2 = new Pessoa("Rafael", 17);
        Pessoa p3 = new Pessoa("Júlia", 18, "julia@email.com");

        p1.exibir();
        p2.exibir();
        p3.exibir();
        p1.apresentar();
        p2.apresentar("Boa noite");
    }
}

// Saída:
// Marina | 0 anos | não informado
// Rafael | 17 anos | não informado
// Júlia | 18 anos | julia@email.com
// Olá, eu sou Marina.
// Boa noite, eu sou Rafael.
