public class Moto extends Veiculo {

    public Moto(String placa) {
        super(placa);
    }

    @Override
    public double calcularPedagio() {
        return 5.00;
    }

    @Override
    public String toString() {
        return "Moto     | " + super.toString();
    }

}
