public class InverterPalavra {

    public static String inverter(String palavra) {
        Pilha pilha = new Pilha(palavra.length());

        for (int i = 0; i < palavra.length(); i++) {
            pilha.empilhar(String.valueOf(palavra.charAt(i)));
        }

        String resultado = "";
        while (!pilha.estaVazia()) {
            resultado = resultado + pilha.desempilhar();
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println("SENAI -> " + inverter("SENAI"));
        System.out.println("JAVA -> " + inverter("JAVA"));
        System.out.println("PILHA -> " + inverter("PILHA"));
    }
}
