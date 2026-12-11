public class TesteImpressao {

    public static void main(String[] args) {

        Fila impressora = new Fila(10);

        impressora.enfileirar("relatorio.pdf");
        impressora.enfileirar("boleto.pdf");
        impressora.enfileirar("contrato.docx");
        impressora.enfileirar("foto.png");

        System.out.println("Documentos na fila: " + impressora.tamanho());

        while (!impressora.estaVazia()) {
            System.out.println("Imprimindo: " + impressora.desenfileirar());
        }
        System.out.println("Documentos na fila: " + impressora.tamanho());
    }
}
