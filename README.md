# Word Processor
Procesador de palabras concurrente construido con **Java** que monitorea un archivo de entrada en tiempo real y escribe cada palabra en mayúsculas a un archivo de salida.

## Tecnologías
- [Java](https://www.java.com/) — lenguaje principal
- [LinkedBlockingQueue](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/LinkedBlockingQueue.html) — cola thread-safe para el patrón productor-consumidor
- [AtomicInteger](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/atomic/AtomicInteger.html) — contadores sin sincronización manual
- [RandomAccessFile](https://docs.oracle.com/javase/8/docs/api/java/io/RandomAccessFile.html) — lectura incremental del archivo de entrada

## Estructura del proyecto
```
├── app/
│   ├── Main.java              # Punto de entrada, arranca los 3 hilos
│   ├── InputFileReader.java   # Hilo productor — monitorea input.txt
│   ├── WordWriter.java        # Hilo consumidor — escribe output.txt
│   ├── StatusChecker.java     # Hilo daemon — imprime estadísticas
│   ├── SharedData.java        # Estado compartido entre hilos
│   └── input.txt              # Archivo de entrada (edítalo en caliente)
├── .gitignore
└── README.md
```

## Requisitos previos
- Java 8+

## Instalación y ejecución
```bash
# Clona el repositorio
git clone https://github.com/tu-usuario/word-processor.git
cd word-processor/app

# Compila
javac *.java

# Ejecuta
java Main
```

Para introducir palabras, edita `input.txt` mientras el programa está corriendo:
```bash
echo "hola mundo desde Java" >> input.txt
```

Para detener el programa, escribe `EXIT` en una línea sola:
```bash
echo "EXIT" >> input.txt
```

## Cómo funciona

El programa arranca 3 hilos que se comunican a través de una `LinkedBlockingQueue`:

```
input.txt  →  InputFileReader  →  wordQueue  →  WordWriter  →  output.txt
                                                    ↑
                                              StatusChecker
                                           (imprime stats cada 10s)
```

- **InputFileReader** escanea `input.txt` cada 500ms y encola las palabras nuevas. Si detecta `EXIT`, mete un *poison pill* en la cola y detiene el programa.
- **WordWriter** consume la cola con `take()`, que bloquea el hilo hasta que haya una palabra disponible, y la escribe en mayúsculas.
- **StatusChecker** es un hilo daemon que imprime estadísticas de progreso cada 10 segundos.

## Conceptos de concurrencia aplicados

| Concepto | Dónde se usa |
|---|---|
| `volatile` | `Main.keepRunning` — visibilidad garantizada entre hilos |
| `LinkedBlockingQueue` | Cola thread-safe entre productor y consumidor |
| `AtomicInteger` | Contadores sin sincronización manual |
| Patrón Producer-Consumer | `InputFileReader` produce, `WordWriter` consume |
| Poison Pill | `__POISON__` desbloquea al consumer al recibir `EXIT` |
| Daemon thread | `StatusChecker` no impide que el programa termine |
| `join()` | `Main` espera a que reader y writer finalicen |
