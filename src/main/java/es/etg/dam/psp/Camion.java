package es.etg.dam.psp;

import java.util.concurrent.CountDownLatch;

public class Camion implements Runnable {
    private final String MSG_INFORMATIVO = "%d - He llegado";

    private CountDownLatch cuenta;
    private int id;

    public Camion(CountDownLatch cuenta, int id) {
        this.cuenta = cuenta;
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println(String.format(MSG_INFORMATIVO, id));
        cuenta.countDown();
    }
}
