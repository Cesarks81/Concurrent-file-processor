import java.io.*;

public class InputFileReader implements Runnable {
    private final String fileName;
    private long currentPos = 0;

    public InputFileReader(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("Creating file: " + fileName);
            }
            
            while (Main.keepRunning) {
                if (file.length() < currentPos) {
                    currentPos = 0;
                }
                
                if (file.length() > currentPos) {
                    try (RandomAccessFile reader = new RandomAccessFile(fileName, "r")) {
                        reader.seek(currentPos);
                        String line;
                        
                        while ((line = reader.readLine()) != null) {

                            if (line.trim().equalsIgnoreCase("EXIT")) {
                            System.out.println("[Reader] EXIT recibido. Deteniendo...");
                            Main.keepRunning = false;
                            SharedData.wordQueue.offer("__POISON__");
                            break;
                            }

                            if (!line.trim().isEmpty()) {
                                SharedData.linesRead.incrementAndGet();
                                
                                for (String word : line.split("\\s+")) {
                                    if (!word.trim().isEmpty()) {
                                        SharedData.wordQueue.put(word.trim());
                                    }
                                }
                            }
                        }
                        
                        currentPos = reader.getFilePointer();
                    }
                }
                
                Thread.sleep(500);
            }
        } catch (IOException e) {
            System.err.println("Error reading : " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Read stopped");
        }
    }
}