public class Fila {

    private String[] itens;
    private int quantidade;

    public Fila(int capacidade) {
        itens = new String[capacidade];
        quantidade = 0;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public boolean estaCheia() {
        return quantidade == itens.length;
    }

    public boolean enfileirar(String item) {
        if (estaCheia()) {
            return false;
        }
        itens[quantidade] = item;
        quantidade++;
        return true;
    }

    public String desenfileirar() {
        if (estaVazia()) {
            return null;
        }
        String primeiro = itens[0];
        for (int i = 0; i < quantidade - 1; i++) {
            itens[i] = itens[i + 1];
        }
        quantidade--;
        itens[quantidade] = null;
        return primeiro;
    }

    public String frente() {
        if (estaVazia()) {
            return null;
        }
        return itens[0];
    }

    public int tamanho() {
        return quantidade;
    }
}
