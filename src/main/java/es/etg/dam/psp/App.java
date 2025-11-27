package es.etg.dam.psp;

import java.util.concurrent.CountDownLatch;

public class App {
    public static final String MSG_FINAL = "Han llegado todos los camiones";
    public static final int NUM_CAMIONES = 5;

    public static void main(String[] args) throws Exception {
        CountDownLatch cuenta = new CountDownLatch(NUM_CAMIONES);

        for (int i = 1; i <= NUM_CAMIONES; i++) {
            Thread hilo = new Thread(new Camion(cuenta, i));
            hilo.start();
        }

        cuenta.await();

        System.out.println(MSG_FINAL);

    }
}