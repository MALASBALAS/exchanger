package es.etgp.balas;

import java.util.concurrent.Exchanger;

public class Hilo extends Thread {

    private String msg;
    private Exchanger<String> exchanger;

    public Hilo(Exchanger<String> exchanger, String msg) {
        this.exchanger = exchanger;
        this.msg = msg;
    }

    @Override
    public void run() {
        try {
            System.out.println("Enviando " + msg);
            String mensaje = exchanger.exchange(msg);
            System.out.println(mensaje);
        } catch (InterruptedException e) {
        }
    }
}
