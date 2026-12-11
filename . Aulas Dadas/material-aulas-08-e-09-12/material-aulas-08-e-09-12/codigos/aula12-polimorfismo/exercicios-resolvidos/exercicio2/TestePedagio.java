public class TestePedagio {

    public static void main(String[] args) {

        Veiculo[] passagens = new Veiculo[5];
        passagens[0] = new Carro("ABC1D23");
        passagens[1] = new Moto("MOT0A12");
        passagens[2] = new Caminhao("CAM2B34", 3);
        passagens[3] = new Carro("XYZ9K87");
        passagens[4] = new Caminhao("TRK5C67", 5);

        System.out.println("=== Passagens no pedágio ===");
        double total = 0;
        for (int i = 0; i < passagens.length; i++) {
            System.out.println(passagens[i]);
            total += passagens[i].calcularPedagio();
        }
        System.out.println("----------------------------");
        System.out.printf("Total arrecadado: R$ %.2f%n", total);
    }
}
