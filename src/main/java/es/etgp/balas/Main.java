package es.etgp.balas;

import java.util.concurrent.Exchanger;

public class Main {

    public static void main(String[] args) {

        Exchanger<String> ex = new Exchanger<>();

        Thread hiloA = new Thread(new Hilo(ex, "Hola"));
        Thread hiloB = new Thread(new Hilo(ex, "Adiós"));

        hiloA.start();
        hiloB.start();
    }
}
