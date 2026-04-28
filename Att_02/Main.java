package Att_02;

public class Main {

    public static void main(String[] args) {

        Carro carro = new Carro("Toyota", "Corolla");
        Moto moto = new Moto("Honda", "CB500");

        carro.exibirDados();
        carro.acelerar();

        moto.exibirDados();
        moto.acelerar();
    }
}