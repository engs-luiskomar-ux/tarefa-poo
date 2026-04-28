package Att_03;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Funcionario> lista = new ArrayList<>();

        lista.add(new Gerente("Carlos", 5000));
        lista.add(new Vendedor("Ana", 3000));

        for (Funcionario f : lista) {
            System.out.println(f.nome + " - Bônus: " + f.calcularBonus());
        }
    }
}