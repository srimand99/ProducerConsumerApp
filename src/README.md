# Producer-Consumer Simulation in Java

This project is a **Producer-Consumer simulation** built in Java, demonstrating multithreading, ExecutorService, and BlockingQueue to solve the classic producer-consumer problem.

## Features
- Multiple producers generate tasks concurrently.
- Multiple consumers process tasks in **batches**.
- Thread-safe communication using a **bounded queue** (`ArrayBlockingQueue`).
- Configurable **delays** and **batch sizes** to simulate real-world scenarios.
- **Graceful shutdown** using shutdown hooks and `AtomicBoolean` flags.

## Components

### `ProducerConsumerApp`
- The main application that sets up producers, consumers, and the queue.
- Creates **ExecutorService** thread pools for producers and consumers.
- Handles graceful shutdown through a shutdown hook.

### `Producer`
- Generates `WorkItem` objects and places them into the queue.
- Can simulate **delays** to mimic real-world production rates.

### `Consumer`
- Fetches `WorkItem` objects from the queue and processes them in batches.
- Simulates **processing time** and handles shutdown safely.

### `WorkItem`
- Represents a unit of work produced by a producer and consumed by a consumer.
- Contains an `id` and `payload` to track tasks.

### `AppConfig`
- Stores configuration for the simulation:
  - Number of producers and consumers
  - Queue capacity
  - Producer/consumer delays
  - Batch sizes
  - Simulation duration

## How to Run
1. Clone the repository:  
   ```bash
   git clone https://github.com/srimand99/ProducerConsumerApp.git
