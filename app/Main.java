public class Main {
    public static volatile boolean keepRunning = true;

    public static void main(String[] args) throws Exception {
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        System.out.println("Starting word processor...");
        
        Thread reader = new Thread(new InputFileReader(inputFile));
        Thread writer = new Thread(new WordWriter(outputFile));
        Thread stats = new Thread(new StatusChecker());

        stats.setDaemon(true);

        reader.start();
        writer.start();
        stats.start();

        System.out.println("Add words to '" + inputFile + "' to see them processed");
        
        reader.join();
        writer.join();
    }
}