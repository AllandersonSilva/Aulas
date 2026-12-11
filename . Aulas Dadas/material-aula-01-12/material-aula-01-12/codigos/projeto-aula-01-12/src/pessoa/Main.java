package pessoa;

public class Main {    
    
    public static void main(String[] args) throws Exception {

        Pessoa pessoa1 = new Pessoa("Marina");
        Pessoa pessoa2 = new Pessoa("Marina", 25);
        Pessoa pessoa3 = new Pessoa("Marina", 25, "marina@teste.com");

        pessoa1.exibir();
        pessoa2.exibir();
        pessoa3.exibir();
        
    }
}
