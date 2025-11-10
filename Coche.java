package Semaforo;

import java.util.concurrent.ThreadLocalRandom;

public class Coche implements Runnable {

    private final Aparcamiento aparcamiento;
    private final String nombre;

    public Coche(Aparcamiento aparcamiento, String nombre) {
        this.aparcamiento = aparcamiento;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            // Intenta entrar al parking
            aparcamiento.entrar(nombre);

            // Simula el tiempo que el coche está aparcado (1 a 4 segundos)
            int tiempo = ThreadLocalRandom.current().nextInt(1000, 4001);
            Thread.sleep(tiempo);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(nombre + " interrumpido.");
        } finally {
            // Siempre sale, aunque haya error o interrupción
            aparcamiento.salir(nombre);
        }
    }
}
