public class Caminhao extends Veiculo {

    private int eixos;

    public Caminhao(String placa, int eixos) {
        super(placa);
        this.eixos = eixos;
    }

    @Override
    public double calcularPedagio() {
        return 8.00 * eixos;
    }

    public int getEixos() {
        return eixos;
    }

    @Override
    public String toString() {
        return "Caminhão | " + super.toString() + " | Eixos: " + eixos;
    }

}
