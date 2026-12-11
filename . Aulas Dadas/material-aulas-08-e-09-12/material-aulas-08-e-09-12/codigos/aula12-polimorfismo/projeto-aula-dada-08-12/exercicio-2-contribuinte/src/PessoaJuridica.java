public class PessoaJuridica extends Contribuinte {    

    //Atributos
    private String cnpj;

    //Construtor
    public PessoaJuridica(String nome, double rendimentos, String cnpj){
        super(nome, rendimentos);
        this.cnpj = cnpj;
    }   
  
    //Metodos
    @Override
    public double calcularImposto() {
       
        return rendimentos * 0.15;
    }

    @Override
    public String toString() {
        
        return super.toString() + " | CNPJ: " + cnpj;
    }

    
    
    

    

}





