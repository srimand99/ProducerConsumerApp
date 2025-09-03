import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class ProducerConsumerApp {
    public static void main(String[] args) throws InterruptedException {
        AppConfig config = AppConfig.defaultConfig();
        System.out.println("=== Producer-Consumer Demo ===");
        System.out.println(config);

        BlockingQueue<WorkItem> queue = new ArrayBlockingQueue<>(config.queueCapacity);
        AtomicBoolean running = new AtomicBoolean(true); // flag to stop producers/consumers

        ExecutorService producerPool = Executors.newFixedThreadPool(config.numProducers);
        ExecutorService consumerPool = Executors.newFixedThreadPool(config.numConsumers);

        // submit producers
        for (int i = 1; i <= 4; i++) {
            producerPool.submit(new Producer(queue, "P" + i, running, config));
        }

        // submit consumers
        for (int i = 1; i <= config.numConsumers; i++) {
            consumerPool.submit(new Consumer(queue, "C" + i, running, config));
        }

        // Add shutdown hook for graceful shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutdown signal received. Initiating graceful shutdown...");
            running.set(false); // stop producers/consumers

            producerPool.shutdown();
            try {
                if (!producerPool.awaitTermination(5000, TimeUnit.MILLISECONDS)) {
                    producerPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                producerPool.shutdownNow();
                Thread.currentThread().interrupt();
            }

            consumerPool.shutdown();
            try {
                if (!consumerPool.awaitTermination(5000, TimeUnit.MILLISECONDS)) {
                    consumerPool.shutdownNow();
                }
            } catch (InterruptedException e) {
                consumerPool.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }));

        // run for configured duration
        Thread.sleep(config.demoDurationMs);
        System.out.println("Time elapsed. Requesting shutdown...");
        System.exit(0); // triggers the shutdown hook
    }
}
