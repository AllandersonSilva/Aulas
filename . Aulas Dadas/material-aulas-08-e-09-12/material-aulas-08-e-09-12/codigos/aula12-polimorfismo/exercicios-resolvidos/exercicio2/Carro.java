public class Carro extends Veiculo {

    public Carro(String placa) {
        super(placa);
    }

    @Override
    public double calcularPedagio() {
        return 10.00;
    }

    @Override
    public String toString() {
        return "Carro    | " + super.toString();
    }

}
