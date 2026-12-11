public class TesteDesfazer {

    public static void main(String[] args) {

        Pilha acoes = new Pilha(10);

        acoes.empilhar("Digitar título");
        acoes.empilhar("Inserir imagem");
        acoes.empilhar("Alterar fonte");
        acoes.empilhar("Inserir tabela");

        System.out.println("Ações registradas: " + acoes.tamanho());

        System.out.println("Desfeito: " + acoes.desempilhar());
        System.out.println("Desfeito: " + acoes.desempilhar());

        System.out.println("Última ação restante: " + acoes.espiar());
        System.out.println("Ações registradas: " + acoes.tamanho());
    }
}
