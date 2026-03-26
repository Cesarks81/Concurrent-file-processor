import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class SharedData {
    public static final LinkedBlockingQueue<String> wordQueue = new LinkedBlockingQueue<>();
    public static final AtomicInteger linesRead = new AtomicInteger(0);
    public static final AtomicInteger wordsWritten = new AtomicInteger(0);
    public static volatile String lastWord = null;
}