public class StatusChecker implements Runnable {
    public void run() {
        try {
            while (Main.keepRunning) {
                Thread.sleep(10000);
                System.out.println("--- Estadísticas ---");
                System.out.println("Lines read: " + SharedData.linesRead.get());
                System.out.println("Words processed: " + SharedData.wordsWritten.get());
                System.out.println("Words in queue: " + SharedData.wordQueue.size());
                System.out.println("--------------");
            }
        } catch (InterruptedException e) {
            System.out.println("Stopped");
        }
    }
}