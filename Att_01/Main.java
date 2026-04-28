package Att_01;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro("Rex"));
        animais.add(new Gato("Mimi"));

        for (Animal a : animais) {
            a.emitirSom();
            a.dormir();
        }
    }
}