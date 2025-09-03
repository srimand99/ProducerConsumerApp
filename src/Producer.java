import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

class Producer implements Runnable {
    private final BlockingQueue<WorkItem> queue;
    private final String name;
    private final AtomicBoolean running;
    private final AppConfig config;
    private final Random random = new Random();

    public Producer(BlockingQueue<WorkItem> queue, String name, AtomicBoolean running, AppConfig config) {
        this.queue = queue;
        this.name = name;
        this.running = running;
        this.config = config;
    }

    @Override
    public void run() {
        try {
            int count = 0;
            while (running.get() && count < config.itemsPerProducer) {
                WorkItem item = new WorkItem(name + "-" + count, "data-" + random.nextInt(1000));
                queue.put(item); // blocks if queue full
                System.out.println("Producer " + name + " Produced: " + item);
                busyWait(randomDelay(config.producerDelayMs));
                count++;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer " + name + " interrupted, stopping...");
        }
    }

    private long randomDelay(long meanMs) {
        long delta = (long)(meanMs * 0.5);
        return meanMs - delta + random.nextInt((int)(2 * delta + 1));
    }

    private void busyWait(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}
