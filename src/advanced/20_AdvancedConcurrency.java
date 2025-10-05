/**
 * Advanced Concurrency Patterns in Java
 * 
 * This example demonstrates advanced concurrency patterns:
 * 1. Fork/Join framework
 * 2. CompletableFuture advanced usage
 * 3. Reactive Streams
 * 4. Actor model concepts
 * 5. Lock-free data structures
 * 6. Thread-safe collections
 * 7. Advanced synchronization
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;
import java.util.stream.*;

// Fork/Join example for parallel computation
class ForkJoinSum extends RecursiveTask<Long> {
    private final int[] array;
    private final int start;
    private final int end;
    private static final int THRESHOLD = 1000;
    
    public ForkJoinSum(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }
    
    @Override
    protected Long compute() {
        if (end - start <= THRESHOLD) {
            // Direct computation for small arrays
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        } else {
            // Split the task
            int mid = (start + end) / 2;
            ForkJoinSum leftTask = new ForkJoinSum(array, start, mid);
            ForkJoinSum rightTask = new ForkJoinSum(array, mid, end);
            
            // Fork subtasks
            leftTask.fork();
            rightTask.fork();
            
            // Join results
            long rightResult = rightTask.join();
            long leftResult = leftTask.join();
            
            return leftResult + rightResult;
        }
    }
}

// Producer-Consumer with blocking queue
class ProducerConsumerExample {
    private final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    
    public void start() {
        // Start producers
        for (int i = 0; i < 2; i++) {
            final int producerId = i;
            executor.submit(() -> {
                try {
                    for (int j = 0; j < 5; j++) {
                        int item = producerId * 10 + j;
                        queue.put(item);
                        System.out.println("Producer " + producerId + " produced: " + item);
                        Thread.sleep(100);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Start consumers
        for (int i = 0; i < 2; i++) {
            final int consumerId = i;
            executor.submit(() -> {
                try {
                    while (true) {
                        Integer item = queue.take();
                        System.out.println("Consumer " + consumerId + " consumed: " + item);
                        Thread.sleep(150);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }
    
    public void shutdown() {
        executor.shutdown();
    }
}

// Lock-free counter using atomic operations
class LockFreeCounter {
    private final AtomicLong counter = new AtomicLong(0);
    
    public void increment() {
        counter.incrementAndGet();
    }
    
    public long getValue() {
        return counter.get();
    }
    
    public long incrementAndGet() {
        return counter.incrementAndGet();
    }
    
    public long getAndIncrement() {
        return counter.getAndIncrement();
    }
    
    public boolean compareAndSet(long expect, long update) {
        return counter.compareAndSet(expect, update);
    }
}

// Thread-safe bounded buffer
class BoundedBuffer<T> {
    private final Semaphore availableItems;
    private final Semaphore availableSpaces;
    private final T[] items;
    private int putIndex, takeIndex;
    
    @SuppressWarnings("unchecked")
    public BoundedBuffer(int capacity) {
        this.availableItems = new Semaphore(0);
        this.availableSpaces = new Semaphore(capacity);
        this.items = (T[]) new Object[capacity];
    }
    
    public void put(T item) throws InterruptedException {
        availableSpaces.acquire();
        synchronized (this) {
            items[putIndex] = item;
            putIndex = (putIndex + 1) % items.length;
        }
        availableItems.release();
    }
    
    public T take() throws InterruptedException {
        availableItems.acquire();
        T item;
        synchronized (this) {
            item = items[takeIndex];
            takeIndex = (takeIndex + 1) % items.length;
        }
        availableSpaces.release();
        return item;
    }
}

public class AdvancedConcurrency {
    public static void main(String[] args) {
        System.out.println("Advanced Concurrency Patterns in Java:");
        
        // Fork/Join framework
        System.out.println("\n1. Fork/Join Framework:");
        demonstrateForkJoin();
        
        // CompletableFuture advanced usage
        System.out.println("\n2. CompletableFuture Advanced Usage:");
        demonstrateCompletableFuture();
        
        // Producer-Consumer pattern
        System.out.println("\n3. Producer-Consumer Pattern:");
        demonstrateProducerConsumer();
        
        // Lock-free data structures
        System.out.println("\n4. Lock-free Data Structures:");
        demonstrateLockFree();
        
        // Thread-safe collections
        System.out.println("\n5. Thread-safe Collections:");
        demonstrateThreadSafeCollections();
        
        // Advanced synchronization
        System.out.println("\n6. Advanced Synchronization:");
        demonstrateAdvancedSynchronization();
        
        // Reactive Streams concepts
        System.out.println("\n7. Reactive Streams Concepts:");
        demonstrateReactiveStreams();
    }
    
    public static void demonstrateForkJoin() {
        System.out.println("Fork/Join framework example:");
        
        // Create large array
        int[] array = new int[1000000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        
        // Sequential sum
        long startTime = System.currentTimeMillis();
        long sequentialSum = 0;
        for (int value : array) {
            sequentialSum += value;
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Sequential sum: " + sequentialSum + 
                          " (Time: " + (endTime - startTime) + "ms)");
        
        // Parallel sum using Fork/Join
        startTime = System.currentTimeMillis();
        ForkJoinPool pool = new ForkJoinPool();
        ForkJoinSum task = new ForkJoinSum(array, 0, array.length);
        long parallelSum = pool.invoke(task);
        endTime = System.currentTimeMillis();
        System.out.println("Parallel sum: " + parallelSum + 
                          " (Time: " + (endTime - startTime) + "ms)");
        
        pool.shutdown();
    }
    
    public static void demonstrateCompletableFuture() {
        System.out.println("CompletableFuture advanced usage:");
        
        // Chaining and combining
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return "Hello";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            sleep(1500);
            return "World";
        });
        
        // Combining futures
        CompletableFuture<String> combined = future1.thenCombine(
            future2,
            (s1, s2) -> s1 + " " + s2 + "!"
        );
        
        // Apply transformation
        CompletableFuture<String> transformed = combined.thenApply(String::toUpperCase);
        
        // Handle result
        transformed.thenAccept(result -> 
            System.out.println("Combined result: " + result)
        );
        
        // Exception handling
        CompletableFuture<String> failingFuture = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            throw new RuntimeException("Something went wrong");
        });
        
        failingFuture.handle((result, throwable) -> {
            if (throwable != null) {
                System.out.println("Handled exception: " + throwable.getMessage());
                return "Recovery value";
            }
            return result;
        }).thenAccept(result -> 
            System.out.println("Final result: " + result)
        );
        
        // Wait for completion
        sleep(3000);
        
        // AllOf and AnyOf
        System.out.println("\nAllOf and AnyOf examples:");
        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(() -> "Task1");
        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(() -> "Task2");
        CompletableFuture<String> cf3 = CompletableFuture.supplyAsync(() -> "Task3");
        
        // AllOf - wait for all to complete
        CompletableFuture<Void> all = CompletableFuture.allOf(cf1, cf2, cf3);
        all.thenRun(() -> {
            try {
                System.out.println("All completed: " + cf1.get() + ", " + cf2.get() + ", " + cf3.get());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        
        // AnyOf - wait for any to complete
        CompletableFuture<Object> any = CompletableFuture.anyOf(cf1, cf2, cf3);
        any.thenAccept(result -> 
            System.out.println("Any completed with: " + result)
        );
        
        sleep(1000);
    }
    
    public static void demonstrateProducerConsumer() {
        System.out.println("Producer-Consumer pattern:");
        ProducerConsumerExample example = new ProducerConsumerExample();
        example.start();
        
        // Let it run for a bit
        sleep(3000);
        example.shutdown();
        System.out.println("Producer-Consumer example completed");
    }
    
    public static void demonstrateLockFree() {
        System.out.println("Lock-free data structures:");
        
        LockFreeCounter counter = new LockFreeCounter();
        ExecutorService executor = Executors.newFixedThreadPool(10);
        
        // Multiple threads incrementing counter
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Final counter value: " + counter.getValue());
        System.out.println("Expected value: 10000");
        
        // Compare and set example
        System.out.println("\nCompare and set example:");
        boolean success = counter.compareAndSet(10000, 20000);
        System.out.println("Compare and set success: " + success);
        System.out.println("New value: " + counter.getValue());
    }
    
    public static void demonstrateThreadSafeCollections() {
        System.out.println("Thread-safe collections:");
        
        // ConcurrentHashMap
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        // Multiple threads modifying map
        for (int i = 0; i < 5; i++) {
            final int threadId = i;
            executor.submit(() -> {
                for (int j = 0; j < 10; j++) {
                    String key = "Thread" + threadId + "-Item" + j;
                    concurrentMap.put(key, threadId * j);
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(3, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
        System.out.println("Sample entries:");
        concurrentMap.entrySet().stream()
            .limit(5)
            .forEach(entry -> 
                System.out.println("  " + entry.getKey() + " = " + entry.getValue()));
        
        // CopyOnWriteArrayList
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        cowList.add("Item1");
        cowList.add("Item2");
        cowList.add("Item3");
        
        System.out.println("\nCopyOnWriteArrayList: " + cowList);
        System.out.println("Safe for concurrent reads while writes are in progress");
    }
    
    public static void demonstrateAdvancedSynchronization() {
        System.out.println("Advanced synchronization:");
        
        // ReadWriteLock example
        ReadWriteLock rwLock = new ReentrantReadWriteLock();
        List<Integer> list = new ArrayList<>();
        
        // Multiple reader threads
        ExecutorService executor = Executors.newFixedThreadPool(6);
        
        // Writer thread
        executor.submit(() -> {
            for (int i = 0; i < 5; i++) {
                rwLock.writeLock().lock();
                try {
                    list.add(i);
                    System.out.println("Writer added: " + i);
                    sleep(100);
                } finally {
                    rwLock.writeLock().unlock();
                }
            }
        });
        
        // Reader threads
        for (int i = 0; i < 3; i++) {
            final int readerId = i;
            executor.submit(() -> {
                for (int j = 0; j < 3; j++) {
                    rwLock.readLock().lock();
                    try {
                        System.out.println("Reader " + readerId + " sees: " + list);
                        sleep(150);
                    } finally {
                        rwLock.readLock().unlock();
                    }
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Final list: " + list);
    }
    
    public static void demonstrateReactiveStreams() {
        System.out.println("Reactive Streams concepts:");
        
        System.out.println("Reactive Streams principles:");
        System.out.println("  1. Asynchronous stream processing");
        System.out.println("  2. Non-blocking backpressure");
        System.out.println("  3. Failure handling");
        System.out.println("  4. Composability");
        
        System.out.println("\nReactive libraries:");
        System.out.println("  Project Reactor (Spring WebFlux)");
        System.out.println("  RxJava");
        System.out.println("  Akka Streams");
        
        System.out.println("\nReactive Streams interfaces:");
        System.out.println("  Publisher - Emits data");
        System.out.println("  Subscriber - Consumes data");
        System.out.println("  Subscription - Controls data flow");
        System.out.println("  Processor - Publisher + Subscriber");
        
        System.out.println("\nBackpressure strategies:");
        System.out.println("  BUFFER - Buffer elements");
        System.out.println("  DROP - Drop elements");
        System.out.println("  LATEST - Keep latest element");
        System.out.println("  ERROR - Signal error");
        
        // Simple reactive example using CompletableFuture as reactive concept
        System.out.println("\nSimple reactive example:");
        CompletableFuture<String> publisher = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return "Data from source";
        });
        
        publisher
            .thenApply(String::toUpperCase)
            .thenApply(s -> "Processed: " + s)
            .thenAccept(result -> 
                System.out.println("Reactive result: " + result)
            );
        
        sleep(2000);
    }
    
    private static void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}