package Semaforo;

public class PrincipalParking {

    public static void main(String[] args) {
        final int PLAZAS = 3;
        final int TOTAL_COCHES = 7;

        // Creamos el aparcamiento con 3 plazas
        Aparcamiento aparcamiento = new Aparcamiento(PLAZAS);

        // Array de hilos para los 7 coches
        Thread[] hilos = new Thread[TOTAL_COCHES];

        // Creamos y arrancamos los hilos
        for (int i = 0; i < TOTAL_COCHES; i++) {
            Coche coche = new Coche(aparcamiento, "Coche-" + (i + 1));
            hilos[i] = new Thread(coche);
            hilos[i].start();
        }

        // Esperamos a que todos terminen
        for (Thread t : hilos) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main interrumpido.");
            }
        }

        System.out.println("Fin de la simulacion.");
    }
}
