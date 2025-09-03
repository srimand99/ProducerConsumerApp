public class AppConfig {
    final int numProducers;
    final int numConsumers;
    final int queueCapacity;
    final int itemsPerProducer;
    final long producerDelayMs;
    final long consumerDelayMs;
    final long demoDurationMs;
    final int batchSize; 

    public AppConfig(int numProducers, int numConsumers, int queueCapacity, int itemsPerProducer,
                     long producerDelayMs, long consumerDelayMs, long demoDurationMs,int batchSize) {
        this.numProducers = numProducers;
        this.numConsumers = numConsumers;
        this.queueCapacity = queueCapacity;
        this.itemsPerProducer = itemsPerProducer;
        this.producerDelayMs = producerDelayMs;
        this.consumerDelayMs = consumerDelayMs;
        this.demoDurationMs = demoDurationMs;
        this.batchSize = batchSize;
    }

    public static AppConfig defaultConfig() {
        return new AppConfig(
                2,      // producers
                3,      // consumers
                10,     // queue capacity
                10,     // items per producer
                200,    // producer delay 
                500,    // consumer delay 
                5000, // demo duration 
                3
        );
    }

    @Override
    public String toString() {
        return "AppConfig{" +
                "producers=" + numProducers +
                ", consumers=" + numConsumers +
                ", capacity=" + queueCapacity +
                ", itemsPerProducer=" + itemsPerProducer +
                ", producerDelayMs=" + producerDelayMs +
                ", consumerDelayMs=" + consumerDelayMs +
                ", durationMs=" + demoDurationMs +
                '}';
    }
}
