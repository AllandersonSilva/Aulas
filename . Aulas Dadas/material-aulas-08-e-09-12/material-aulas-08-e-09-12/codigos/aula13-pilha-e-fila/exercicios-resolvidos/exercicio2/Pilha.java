public class Pilha {

    private String[] itens;
    private int topo;

    public Pilha(int capacidade) {
        itens = new String[capacidade];
        topo = -1;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == itens.length - 1;
    }

    public boolean empilhar(String item) {
        if (estaCheia()) {
            return false;
        }
        topo++;
        itens[topo] = item;
        return true;
    }

    public String desempilhar() {
        if (estaVazia()) {
            return null;
        }
        String item = itens[topo];
        itens[topo] = null;
        topo--;
        return item;
    }

    public String espiar() {
        if (estaVazia()) {
            return null;
        }
        return itens[topo];
    }

    public int tamanho() {
        return topo + 1;
    }
}
