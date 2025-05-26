public class EjemploThreads {

    public static void main(String[] args) {
        System.out.println("Hola Mundo!");

        // Crear dos hilos con diferentes configuraciones
        Thread thread1 = new Thread(new Runnable() {
            public void run() {
                
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            public void run() {
                ejecutarHilo("Thread-2", 10, 500);
            }
        });

        // Iniciar los hilos
        thread1.start();
        thread2.start();

        // Esperar a que terminen
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Threads interrumpidos");
        }

        System.out.println("Ambos hilos han terminado.");
    }

    // Método común que simula el trabajo del hilo
    public static void ejecutarHilo(String nombre, int iteraciones, int tiempoEspera) {
        for (int i = 1; i <= iteraciones; i++) {
            System.out.println(nombre + " - Iteración " + i);
            try {
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                System.out.println(nombre + " interrumpido.");
                return;
            }
        }
        System.out.println(nombre + " ha terminado.");
    }
}
