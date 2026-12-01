package contaBancaria;
public class Main {
    public static void main(String[] args) throws Exception {

        ContaBancaria conta = new ContaBancaria("Carla Gomes", 101, 20011);
        
                

         System.out.println(conta.getTitular());
        conta.setTitular("Carla Gomes Souza");

        System.out.println(conta.getTitular());

        conta.setTitular("Bruna Guedes");

        System.out.println(conta.getTitular());



        System.out.println(conta.getSaldo());
        conta.depositar(500);
        System.out.println(conta.getSaldo());
        conta.sacar(300);
        System.out.println(conta.getSaldo());

        conta.setTitular(" ");

        System.out.println(conta.getTitular());
        System.out.println(conta.getNumeroAgencia());
        System.out.println(conta.getNumeroConta());
        System.out.println(conta.getSaldo());
       
        

    }
}
