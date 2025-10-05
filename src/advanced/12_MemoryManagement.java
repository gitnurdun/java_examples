/**
 * Memory Management and JVM Internals in Java
 * 
 * This example demonstrates memory management and JVM concepts:
 * 1. Heap and stack memory
 * 2. Garbage collection
 * 3. Memory leaks and prevention
 * 4. JVM tuning parameters
 * 5. Object lifecycle
 * 6. String pool and intern()
 * 7. Weak references
 */
import java.lang.ref.*;
import java.util.*;

public class MemoryManagement {
    // Class to demonstrate object lifecycle
    static class SampleObject {
        private String data;
        private static int instanceCount = 0;
        private int id;
        
        public SampleObject(String data) {
            this.data = data;
            this.id = ++instanceCount;
            System.out.println("SampleObject #" + id + " created");
        }
        
        @Override
        protected void finalize() throws Throwable {
            System.out.println("SampleObject #" + id + " finalized");
            super.finalize();
        }
        
        @Override
        public String toString() {
            return "SampleObject #" + id + ": " + data;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Memory Management and JVM Internals:");
        
        // Demonstrate heap vs stack
        System.out.println("\n1. Heap vs Stack Memory:");
        demonstrateHeapVsStack();
        
        // String pool demonstration
        System.out.println("\n2. String Pool:");
        demonstrateStringPool();
        
        // Garbage collection demonstration
        System.out.println("\n3. Garbage Collection:");
        demonstrateGarbageCollection();
        
        // Weak references
        System.out.println("\n4. Weak References:");
        demonstrateWeakReferences();
        
        // Memory leak example
        System.out.println("\n5. Memory Leak Prevention:");
        demonstrateMemoryLeakPrevention();
        
        // JVM memory information
        System.out.println("\n6. JVM Memory Information:");
        displayJVMMemoryInfo();
    }
    
    public static void demonstrateHeapVsStack() {
        // Stack memory - local variables
        int stackVariable = 42;  // Stored in stack
        System.out.println("Stack variable: " + stackVariable);
        
        // Heap memory - objects
        SampleObject heapObject = new SampleObject("Stored in heap");  // Object in heap
        System.out.println("Heap object: " + heapObject);
        
        // Method call - parameters and local variables in stack
        calculateSum(10, 20);
    }
    
    public static int calculateSum(int a, int b) {
        int sum = a + b;  // 'sum', 'a', 'b' stored in stack frame
        return sum;
    }
    
    public static void demonstrateStringPool() {
        // String literals are stored in string pool
        String str1 = "Hello";     // Stored in string pool
        String str2 = "Hello";     // Points to same object in pool
        String str3 = new String("Hello");  // New object in heap
        String str4 = str3.intern();  // Points to object in string pool
        
        System.out.println("str1 == str2: " + (str1 == str2));  // true
        System.out.println("str1 == str3: " + (str1 == str3));  // false
        System.out.println("str1 == str4: " + (str1 == str4));  // true
        System.out.println("str3 == str4: " + (str3 == str4));  // false
    }
    
    public static void demonstrateGarbageCollection() {
        System.out.println("Creating objects for GC demonstration...");
        
        // Create objects
        List<SampleObject> objects = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            objects.add(new SampleObject("Object #" + i));
        }
        
        // Display initial memory
        displayMemoryUsage("Before removing references");
        
        // Remove references
        objects.clear();
        System.out.println("References removed, objects eligible for GC");
        
        // Display memory after removing references
        displayMemoryUsage("After removing references");
        
        // Suggest garbage collection
        System.out.println("Suggesting garbage collection...");
        System.gc();  // Suggestion only, not guaranteed
        
        // Display memory after GC suggestion
        displayMemoryUsage("After GC suggestion");
        
        // Note: finalize() may be called, but timing is not guaranteed
    }
    
    public static void demonstrateWeakReferences() {
        System.out.println("Weak References demonstration:");
        
        // Strong reference
        String strongRef = new String("Strong Reference");
        
        // Weak reference
        WeakReference<String> weakRef = new WeakReference<>(new String("Weak Reference"));
        
        System.out.println("Strong reference: " + strongRef);
        System.out.println("Weak reference get(): " + weakRef.get());
        
        // Clear strong reference
        strongRef = null;
        
        // The weakly referenced object may be garbage collected
        System.out.println("After clearing strong reference:");
        System.out.println("Weak reference get(): " + weakRef.get());
        
        // Force GC to demonstrate weak reference behavior
        System.gc();
        try {
            Thread.sleep(100);  // Give GC time to run
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("After GC:");
        System.out.println("Weak reference get(): " + weakRef.get());
    }
    
    public static void demonstrateMemoryLeakPrevention() {
        System.out.println("Memory leak prevention examples:");
        
        // Bad practice - static collection holding object references
        System.out.println("1. Static collections can cause memory leaks");
        // Instead of:
        // static List<Object> staticList = new ArrayList<>();
        // Use WeakHashMap for caches:
        Map<Object, Object> cache = new WeakHashMap<>();
        System.out.println("Use WeakHashMap for caches to prevent memory leaks");
        
        // Bad practice - not closing resources
        System.out.println("2. Always close resources");
        // Use try-with-resources instead of manual closing
        System.out.println("Use try-with-resources for automatic resource management");
        
        // Inner classes holding references
        System.out.println("3. Be careful with inner classes");
        // Static nested classes don't hold implicit reference to outer class
        System.out.println("Use static nested classes when possible");
    }
    
    public static void displayJVMMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();
        
        long maxMemory = runtime.maxMemory();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        
        System.out.println("JVM Memory Information:");
        System.out.println("Max memory: " + formatBytes(maxMemory));
        System.out.println("Total memory: " + formatBytes(totalMemory));
        System.out.println("Free memory: " + formatBytes(freeMemory));
        System.out.println("Used memory: " + formatBytes(usedMemory));
        
        // Memory usage percentage
        double usagePercentage = (double) usedMemory / totalMemory * 100;
        System.out.println("Memory usage: " + String.format("%.2f", usagePercentage) + "%");
    }
    
    public static void displayMemoryUsage(String label) {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println(label + " - Used memory: " + formatBytes(usedMemory));
    }
    
    public static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.2f KB", bytes / 1024.0);
        if (bytes < 1024 * 1024 * 1024) return String.format("%.2f MB", bytes / (1024.0 * 1024));
        return String.format("%.2f GB", bytes / (1024.0 * 1024 * 1024));
    }
}