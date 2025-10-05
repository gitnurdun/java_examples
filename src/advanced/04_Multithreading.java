/**
 * Multithreading and Concurrency in Java
 * 
 * This example demonstrates multithreading in Java:
 * 1. Creating threads (extending Thread, implementing Runnable)
 * 2. Thread lifecycle and states
 * 3. Thread synchronization (synchronized keyword, locks)
 * 4. Thread communication (wait, notify, notifyAll)
 * 5. Thread pools (ExecutorService)
 * 6. Callable and Future
 * 7. Concurrent collections
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

public class MultithreadingExample {
    // Shared resource for synchronization examples
    private static int counter = 0;
    private static final Object lock = new Object();
    
    public static void main(String[] args) {
        System.out.println("Multithreading and Concurrency in Java:");
        
        // Creating threads
        System.out.println("\n1. Creating Threads:");
        
        // Method 1: Extending Thread class
        MyThread thread1 = new MyThread("Thread-1");
        thread1.start();
        
        // Method 2: Implementing Runnable interface
        Thread thread2 = new Thread(new MyRunnable("Thread-2"));
        thread2.start();
        
        // Waiting for threads to complete
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Thread synchronization problem
        System.out.println("\n2. Thread Synchronization Problem:");
        counter = 0;  // Reset counter
        Thread[] threads = new Thread[5];
        
        // Create 5 threads that increment counter 1000 times each
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter++;  // Race condition - multiple threads accessing shared resource
                }
            });
            threads[i].start();
        }
        
        // Wait for all threads to complete
        for (int i = 0; i < 5; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Counter value (without synchronization): " + counter);
        // Expected: 5000, Actual: < 5000 due to race condition
        
        // Synchronized method
        System.out.println("\n3. Synchronized Method:");
        counter = 0;  // Reset counter
        Thread[] syncThreads = new Thread[5];
        
        for (int i = 0; i < 5; i++) {
            syncThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    incrementCounter();  // Synchronized method
                }
            });
            syncThreads[i].start();
        }
        
        // Wait for all threads to complete
        for (int i = 0; i < 5; i++) {
            try {
                syncThreads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Counter value (with synchronized method): " + counter);
        
        // Synchronized block
        System.out.println("\n4. Synchronized Block:");
        counter = 0;  // Reset counter
        Thread[] syncBlockThreads = new Thread[5];
        
        for (int i = 0; i < 5; i++) {
            syncBlockThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    synchronized (lock) {
                        counter++;  // Synchronized block
                    }
                }
            });
            syncBlockThreads[i].start();
        }
        
        // Wait for all threads to complete
        for (int i = 0; i < 5; i++) {
            try {
                syncBlockThreads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Counter value (with synchronized block): " + counter);
        
        // ReentrantLock
        System.out.println("\n5. ReentrantLock:");
        counter = 0;  // Reset counter
        ReentrantLock reentrantLock = new ReentrantLock();
        Thread[] lockThreads = new Thread[5];
        
        for (int i = 0; i < 5; i++) {
            lockThreads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    reentrantLock.lock();
                    try {
                        counter++;
                    } finally {
                        reentrantLock.unlock();  // Always release lock in finally block
                    }
                }
            });
            lockThreads[i].start();
        }
        
        // Wait for all threads to complete
        for (int i = 0; i < 5; i++) {
            try {
                lockThreads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Counter value (with ReentrantLock): " + counter);
        
        // Thread communication with wait/notify
        System.out.println("\n6. Thread Communication (wait/notify):");
        SharedBuffer buffer = new SharedBuffer();
        
        Thread producer = new Thread(new Producer(buffer), "Producer");
        Thread consumer = new Thread(new Consumer(buffer), "Consumer");
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Thread pools
        System.out.println("\n7. Thread Pools:");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Submitting tasks to thread pool
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " executed by " + 
                                 Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);  // Simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        // Shutdown thread pool
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }
        
        // Callable and Future
        System.out.println("\n8. Callable and Future:");
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        
        Callable<Integer> task = () -> {
            System.out.println("Callable task executing...");
            Thread.sleep(2000);  // Simulate work
            return 42;  // Return result
        };
        
        Future<Integer> future = executorService.submit(task);
        
        try {
            // This will block until result is available
            Integer result = future.get(5, TimeUnit.SECONDS);
            System.out.println("Callable result: " + result);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            e.printStackTrace();
        }
        
        executorService.shutdown();
        
        // Concurrent collections
        System.out.println("\n9. Concurrent Collections:");
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        
        // Multiple threads can safely modify ConcurrentHashMap
        ExecutorService concurrentExecutor = Executors.newFixedThreadPool(3);
        
        for (int i = 1; i <= 3; i++) {
            final int threadId = i;
            concurrentExecutor.submit(() -> {
                for (int j = 1; j <= 3; j++) {
                    String key = "Thread" + threadId + "-Item" + j;
                    concurrentMap.put(key, threadId * j);
                    System.out.println(Thread.currentThread().getName() + 
                                     " added " + key + " = " + (threadId * j));
                }
            });
        }
        
        concurrentExecutor.shutdown();
        try {
            if (!concurrentExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                concurrentExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            concurrentExecutor.shutdownNow();
        }
        
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
        concurrentMap.forEach((key, value) -> 
            System.out.println(key + " = " + value));
    }
    
    // Synchronized method
    public static synchronized void incrementCounter() {
        counter++;
    }
}

// Thread by extending Thread class
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " - Count: " + i);
            try {
                Thread.sleep(500);  // Sleep for 500ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

// Thread by implementing Runnable interface
class MyRunnable implements Runnable {
    private String name;
    
    public MyRunnable(String name) {
        this.name = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " - Count: " + i);
            try {
                Thread.sleep(700);  // Sleep for 700ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

// Shared buffer for producer-consumer example
class SharedBuffer {
    private int contents;
    private boolean available = false;
    
    public synchronized int get() {
        while (!available) {
            try {
                wait();  // Wait until something is available
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        available = false;
        notifyAll();  // Notify waiting producers
        return contents;
    }
    
    public synchronized void put(int value) {
        while (available) {
            try {
                wait();  // Wait until buffer is empty
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        contents = value;
        available = true;
        notifyAll();  // Notify waiting consumers
    }
}

// Producer class
class Producer implements Runnable {
    private SharedBuffer buffer;
    
    public Producer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.put(i);
            System.out.println("Producer produced: " + i);
            try {
                Thread.sleep(1000);  // Sleep for 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

// Consumer class
class Consumer implements Runnable {
    private SharedBuffer buffer;
    
    public Consumer(SharedBuffer buffer) {
        this.buffer = buffer;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            int value = buffer.get();
            System.out.println("Consumer consumed: " + value);
            try {
                Thread.sleep(1500);  // Sleep for 1.5 seconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}