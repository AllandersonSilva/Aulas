public class TesteFila {

    public static void main(String[] args) {

        Fila atendimento = new Fila(10);

        atendimento.enfileirar("Ana");
        atendimento.enfileirar("Bruno");
        atendimento.enfileirar("Carla");
        atendimento.enfileirar("Diego");

        System.out.println("Pessoas na fila: " + atendimento.tamanho());
        System.out.println("Atendido: " + atendimento.desenfileirar());
        System.out.println("Atendido: " + atendimento.desenfileirar());

        atendimento.enfileirar("Elisa");
        System.out.println("Chegou Elisa. Próximo: " + atendimento.frente());

        while (!atendimento.estaVazia()) {
            System.out.println("Atendido: " + atendimento.desenfileirar());
        }
        System.out.println("Fila vazia: " + atendimento.estaVazia());
    }
}
