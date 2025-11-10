package Semaforo;

import java.util.concurrent.Semaphore;

public class Aparcamiento {

    // Controla cuántos coches pueden estar dentro al mismo tiempo
    private final Semaphore plazas;

    // Solo para mostrar cuántas plazas están ocupadas
    private int ocupadas = 0;

    public Aparcamiento(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("Capacidad invalida");
        // true -> los hilos entran en orden (FIFO)
        this.plazas = new Semaphore(capacidad, true);
    }

    // Método que bloquea hasta que haya plaza libre
    public void entrar(String coche) throws InterruptedException {
        System.out.println(coche + " esperando plaza...");
        plazas.acquire(); // coge una plaza (si no hay, espera)
        synchronized (this) {
            ocupadas++;
            System.out.println(coche + " ENTRA | Ocupadas: " + ocupadas);
        }
    }

    // Libera una plaza cuando el coche se va
    public void salir(String coche) {
        synchronized (this) {
            ocupadas = Math.max(0, ocupadas - 1);
            System.out.println(coche + " SALE  | Ocupadas: " + ocupadas);
        }
        plazas.release(); // libera la plaza
    }
}
