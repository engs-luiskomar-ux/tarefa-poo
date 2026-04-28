package Att_02;

public abstract class Veiculo {

    String marca;
    String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public abstract void acelerar();

    public void exibirDados() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo);
    }
}