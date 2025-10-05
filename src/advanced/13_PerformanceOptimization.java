/**
 * Performance Optimization and Best Practices in Java
 * 
 * This example demonstrates performance optimization techniques:
 * 1. Object pooling
 * 2. Lazy initialization
 * 3. Efficient data structures
 * 4. Avoiding common performance pitfalls
 * 5. Microbenchmarking with JMH concepts
 * 6. Concurrency optimization
 * 7. Resource management
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

public class PerformanceOptimization {
    // Object pool example
    static class ObjectPool<T> {
        private final Queue<T> pool = new ConcurrentLinkedQueue<>();
        private final Supplier<T> factory;
        private final int maxSize;
        private final AtomicInteger createdCount = new AtomicInteger(0);
        
        public ObjectPool(Supplier<T> factory, int maxSize) {
            this.factory = factory;
            this.maxSize = maxSize;
        }
        
        public T acquire() {
            T object = pool.poll();
            if (object == null) {
                object = factory.get();
                createdCount.incrementAndGet();
            }
            return object;
        }
        
        public void release(T object) {
            if (pool.size() < maxSize) {
                // Reset object state if needed
                pool.offer(object);
            }
        }
        
        public int getCreatedCount() {
            return createdCount.get();
        }
        
        public int getPoolSize() {
            return pool.size();
        }
    }
    
    // Expensive object for pooling
    static class ExpensiveObject {
        private final byte[] data = new byte[1024];  // Simulate expensive object
        private int id;
        private static int counter = 0;
        
        public ExpensiveObject() {
            this.id = ++counter;
        }
        
        public int getId() {
            return id;
        }
        
        public void reset() {
            // Reset object state for reuse
        }
        
        @Override
        public String toString() {
            return "ExpensiveObject #" + id;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Performance Optimization and Best Practices:");
        
        // Object pooling
        System.out.println("\n1. Object Pooling:");
        demonstrateObjectPooling();
        
        // Lazy initialization
        System.out.println("\n2. Lazy Initialization:");
        demonstrateLazyInitialization();
        
        // Efficient data structures
        System.out.println("\n3. Efficient Data Structures:");
        demonstrateEfficientDataStructures();
        
        // Concurrency optimization
        System.out.println("\n4. Concurrency Optimization:");
        demonstrateConcurrencyOptimization();
        
        // Resource management
        System.out.println("\n5. Resource Management:");
        demonstrateResourceManagement();
        
        // Performance pitfalls
        System.out.println("\n6. Avoiding Performance Pitfalls:");
        demonstratePerformancePitfalls();
    }
    
    public static void demonstrateObjectPooling() {
        // Create object pool
        ObjectPool<ExpensiveObject> pool = new ObjectPool<>(ExpensiveObject::new, 5);
        
        System.out.println("Creating and using objects without pooling:");
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 10; i++) {
            ExpensiveObject obj = new ExpensiveObject();  // Always creates new object
            // Use object
            System.out.println("Created: " + obj);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Time without pooling: " + (endTime - startTime) + "ms");
        
        System.out.println("\nCreating and using objects with pooling:");
        startTime = System.currentTimeMillis();
        List<ExpensiveObject> usedObjects = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            ExpensiveObject obj = pool.acquire();  // Reuse or create
            usedObjects.add(obj);
            System.out.println("Acquired: " + obj);
        }
        
        // Release objects back to pool
        for (ExpensiveObject obj : usedObjects) {
            obj.reset();  // Reset state
            pool.release(obj);
        }
        endTime = System.currentTimeMillis();
        System.out.println("Time with pooling: " + (endTime - startTime) + "ms");
        System.out.println("Objects created: " + pool.getCreatedCount());
        System.out.println("Objects in pool: " + pool.getPoolSize());
    }
    
    public static void demonstrateLazyInitialization() {
        System.out.println("Lazy initialization example:");
        
        // Eager initialization
        EagerInitialization eager = new EagerInitialization();
        System.out.println("Eager initialization - resource created immediately");
        
        // Lazy initialization
        LazyInitialization lazy = new LazyInitialization();
        System.out.println("Lazy initialization - resource not created yet");
        lazy.getResource();  // Resource created on first access
        lazy.getResource();  // Resource reused on subsequent access
    }
    
    public static void demonstrateEfficientDataStructures() {
        System.out.println("Efficient data structures comparison:");
        
        int size = 100000;
        
        // ArrayList vs LinkedList for random access
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        
        // Random access performance
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            int index = (int) (Math.random() * size);
            int value = arrayList.get(index);  // O(1)
        }
        long endTime = System.currentTimeMillis();
        System.out.println("ArrayList random access: " + (endTime - startTime) + "ms");
        
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            int index = (int) (Math.random() * size);
            int value = ((LinkedList<Integer>) linkedList).get(index);  // O(n)
        }
        endTime = System.currentTimeMillis();
        System.out.println("LinkedList random access: " + (endTime - startTime) + "ms");
        
        // HashSet vs TreeSet for lookups
        Set<Integer> hashSet = new HashSet<>(arrayList);
        Set<Integer> treeSet = new TreeSet<>(arrayList);
        
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            int value = (int) (Math.random() * size);
            boolean contains = hashSet.contains(value);  // O(1)
        }
        endTime = System.currentTimeMillis();
        System.out.println("HashSet lookup: " + (endTime - startTime) + "ms");
        
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            int value = (int) (Math.random() * size);
            boolean contains = treeSet.contains(value);  // O(log n)
        }
        endTime = System.currentTimeMillis();
        System.out.println("TreeSet lookup: " + (endTime - startTime) + "ms");
    }
    
    public static void demonstrateConcurrencyOptimization() {
        System.out.println("Concurrency optimization examples:");
        
        // Using AtomicInteger instead of synchronized
        System.out.println("1. Atomic operations vs synchronized:");
        
        // Synchronized approach
        long startTime = System.currentTimeMillis();
        Counter synchronizedCounter = new Counter();
        ExecutorService executor = Executors.newFixedThreadPool(10);
        
        for (int i = 0; i < 1000; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 100; j++) {
                    synchronizedCounter.increment();
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        endTime = System.currentTimeMillis();
        System.out.println("Synchronized counter: " + synchronizedCounter.getValue() + 
                          " (Time: " + (endTime - startTime) + "ms)");
        
        // Atomic approach
        startTime = System.currentTimeMillis();
        AtomicCounter atomicCounter = new AtomicCounter();
        ExecutorService executor2 = Executors.newFixedThreadPool(10);
        
        for (int i = 0; i < 1000; i++) {
            executor2.submit(() -> {
                for (int j = 0; j < 100; j++) {
                    atomicCounter.increment();
                }
            });
        }
        
        executor2.shutdown();
        try {
            executor2.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        endTime = System.currentTimeMillis();
        System.out.println("Atomic counter: " + atomicCounter.getValue() + 
                          " (Time: " + (endTime - startTime) + "ms)");
    }
    
    public static void demonstrateResourceManagement() {
        System.out.println("Resource management best practices:");
        System.out.println("1. Use try-with-resources for automatic resource management");
        System.out.println("2. Implement proper cleanup in finally blocks");
        System.out.println("3. Use connection pooling for database connections");
        System.out.println("4. Close streams, readers, writers properly");
        
        // Example of try-with-resources
        System.out.println("\nTry-with-resources example:");
        try (StringWriter writer = new StringWriter();
             PrintWriter pw = new PrintWriter(writer)) {
            pw.println("Hello, World!");
            System.out.println("Written: " + writer.toString());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
    
    public static void demonstratePerformancePitfalls() {
        System.out.println("Avoiding performance pitfalls:");
        
        // String concatenation in loops
        System.out.println("1. String concatenation vs StringBuilder:");
        
        long startTime = System.currentTimeMillis();
        String result1 = "";
        for (int i = 0; i < 1000; i++) {
            result1 += "a";  // Inefficient - creates new String each time
        }
        long endTime = System.currentTimeMillis();
        System.out.println("String concatenation: " + (endTime - startTime) + "ms");
        
        startTime = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("a");  // Efficient - modifies same object
        }
        String result2 = sb.toString();
        endTime = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (endTime - startTime) + "ms");
        
        // Unnecessary object creation
        System.out.println("\n2. Avoid unnecessary object creation:");
        System.out.println("   - Reuse immutable objects when possible");
        System.out.println("   - Use static factory methods");
        System.out.println("   - Cache expensive objects");
    }
}

// Eager initialization example
class EagerInitialization {
    private final ExpensiveResource resource = new ExpensiveResource();
    
    public ExpensiveResource getResource() {
        return resource;
    }
}

// Lazy initialization example
class LazyInitialization {
    private ExpensiveResource resource;
    
    public synchronized ExpensiveResource getResource() {
        if (resource == null) {
            System.out.println("Creating expensive resource...");
            resource = new ExpensiveResource();
        }
        return resource;
    }
}

// Expensive resource for demonstration
class ExpensiveResource {
    public ExpensiveResource() {
        // Simulate expensive initialization
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Expensive resource created");
    }
}

// Synchronized counter
class Counter {
    private int value = 0;
    
    public synchronized void increment() {
        value++;
    }
    
    public synchronized int getValue() {
        return value;
    }
}

// Atomic counter
class AtomicCounter {
    private AtomicInteger value = new AtomicInteger(0);
    
    public void increment() {
        value.incrementAndGet();
    }
    
    public int getValue() {
        return value.get();
    }
}