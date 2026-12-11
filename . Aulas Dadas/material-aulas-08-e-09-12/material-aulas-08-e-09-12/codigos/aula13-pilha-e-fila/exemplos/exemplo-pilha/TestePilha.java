public class TestePilha {

    public static void main(String[] args) {

        Pilha historico = new Pilha(5);

        historico.empilhar("firjan.com.br");
        historico.empilhar("firjan.com.br/senai");
        historico.empilhar("firjan.com.br/senai/cursos");

        System.out.println("Página atual: " + historico.espiar());
        System.out.println("Páginas no histórico: " + historico.tamanho());

        System.out.println("Voltar -> saiu: " + historico.desempilhar());
        System.out.println("Página atual: " + historico.espiar());

        System.out.println("Voltar -> saiu: " + historico.desempilhar());
        System.out.println("Página atual: " + historico.espiar());
        System.out.println("Páginas no histórico: " + historico.tamanho());
    }
}
