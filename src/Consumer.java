import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

class Consumer implements Runnable {
    private final BlockingQueue<WorkItem> queue;
    private final String name;
    private final AtomicBoolean running;
    private final AppConfig config;
    private final Random random = new Random();

    public Consumer(BlockingQueue<WorkItem> queue, String name, AtomicBoolean running, AppConfig config) {
        this.queue = queue;
        this.name = name;
        this.running = running;
        this.config = config;
    }

    @Override
    public void run() {
        List<WorkItem> batch = new ArrayList<>(config.batchSize);
        try {
            while (running.get() || !queue.isEmpty()) {
                batch.clear();

                // take first item with timeout
                WorkItem first = queue.poll(200, TimeUnit.MILLISECONDS);
                if (first != null) {
                    batch.add(first);
                    queue.drainTo(batch, config.batchSize - 1);
                }

                // process batch
                for (WorkItem item : batch) {
                    process(item);
                    System.out.println("Consumer " + name + " Processed: " + item);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer " + name + " interrupted, shutting down...");
            Thread.currentThread().interrupt();
        }
    }

    private void process(WorkItem item) throws InterruptedException {
        long base = config.consumerDelayMs;
        long jitter = (long)(base * 0.5);
        long delay = base - jitter + random.nextInt((int)(2 * jitter + 1));
        Thread.sleep(delay);
    }
}
