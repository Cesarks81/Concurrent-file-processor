import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WordWriter implements Runnable {
    private final String outputPath;

    public WordWriter(String outputPath) {
        this.outputPath = outputPath;
    }

    public void run() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            while (true) {
                String word = SharedData.wordQueue.take();

                if ("__POISON__".equals(word)) break;

                writer.write(word.toUpperCase());
                writer.newLine();
                writer.flush();
                SharedData.lastWord = word;
                SharedData.wordsWritten.incrementAndGet();
            }
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Word writer stopped");
        }
    }
}