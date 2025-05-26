import java.nio.file.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<String> lineas = new ArrayList<>();
    static int palabrasEnMemoria = 0;
    static int palabrasEscritas = 0;
    static volatile boolean lecturaTerminada = false;
    static volatile boolean escrituraTerminada = false;

    public static void main(String[] args) {
        Thread thread1 = new Thread(new Runnable() {
            public void run() {
                try {
                    lineas = Files.readAllLines(Paths.get("entrada.txt"));
                    System.out.println("thread1: leyendo archivo");
                    for (String linea : lineas) {
                        palabrasEnMemoria += linea.split("\\s+").length;
                    }
                    lecturaTerminada = true;
                } catch (IOException exception) {
                    System.out.println("Error en thread1: " + exception.getMessage());
                }
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            public void run() {
                try {
                    List<String> lineasMayusculas = new ArrayList<>();
                    for (String linea : lineas) {
                        lineasMayusculas.add(linea.toUpperCase());
                        palabrasEscritas += linea.split("\\s+").length;
                        Thread.sleep(1000);
                    }
                    Files.write(Paths.get("salida.txt"), lineasMayusculas);
                    escrituraTerminada = true;
                } catch (IOException | InterruptedException exception) {
                    System.out.println("Error en thread2: " + exception.getMessage());
                }
            }
        });

        Thread thread3 = new Thread(() -> {
            try {
                while (!lecturaTerminada || !escrituraTerminada) {
                    System.out.println("\n--- Estadísticas en tiempo real ---");
                    System.out.println("Líneas leídas: " + lineas.size());
                    System.out.println("Palabras en memoria: " + palabrasEnMemoria);
                    System.out.println("Palabras escritas: " + palabrasEscritas);
                    System.out.println("-----------------------------------\n");

                    Thread.sleep(10000); // Espera 10 segundos
                }
            } catch (InterruptedException e) {
                System.out.println("thread3 interrumpido");
            }
        });

        thread1.start();
        thread3.start();

        try {
            thread1.join(); // Espera a que thread1 termine
        } catch (InterruptedException e) {
            System.out.println("Thread1 interrumpido");
        }
        thread2.start();

        try {
            thread2.join(); // Espera a que thread2 termine
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Thread2 interrumpido");
        }

        System.out.println("Procesamiento terminado.");
    }
}
