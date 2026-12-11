public class ExemploApresentar {

    // versão 1: sem parâmetros
    static void apresentar() {
        System.out.println("Olá, turma!");
    }

    // versão 2: um parâmetro String
    static void apresentar(String mensagem) {
        System.out.println(mensagem + ", turma!");
    }

    // versão 3: dois parâmetros String
    static void apresentar(String texto1, String texto2) {
        System.out.println(texto1 + ", eu sou " + texto2 + ".");
    }

    public static void main(String[] args) {
        apresentar();                        // nenhum argumento -> versão 1
        apresentar("Bom dia");               // uma String       -> versão 2
        apresentar("Boa noite", "Rafael");   // duas Strings     -> versão 3
    }
}

// Saída:
// Olá, turma!
// Bom dia, turma!
// Boa noite, eu sou Rafael.
