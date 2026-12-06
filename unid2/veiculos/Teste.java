package veiculos;

public class Teste {
    public static void main(String[] args) {
        Carro carro = new Carro("Chevrolet", "Tracker", 2026, 0, 4);
        Carro carroAntigo = new Carro("VolksWagen", "Fox", 2010, 134000.0, 4);
        Moto moto = new Moto("Honda", "CG 160", 2024, 15000.0, 160);
        Moto motoGrande = new Moto("Yamaha", "MT-07", 2022, 50000.0, 680);
        Moto motoAntiga = new Moto("Honda", "Pop", 2007, 6000.0, 110);

        System.out.println(carro);
        System.out.println("IPVA: R$ " + carro.calcularIPVA());
        System.out.println(carroAntigo);
        System.out.println("IPVA: R$ " + carroAntigo.calcularIPVA());
        System.out.println(moto);
        System.out.println("IPVA: R$ " + moto.calcularIPVA());
        System.out.println(motoGrande);
        System.out.println("IPVA: R$ " + motoGrande.calcularIPVA());
        System.out.println(motoAntiga);
        System.out.println("IPVA: R$ " + motoAntiga.calcularIPVA());

    }
}
