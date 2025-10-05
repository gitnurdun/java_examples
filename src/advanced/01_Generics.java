/**
 * Generics in Java
 * 
 * This example demonstrates generics in Java:
 * 1. Generic classes and methods
 * 2. Bounded type parameters
 * 3. Wildcards (?)
 * 4. Generic interfaces
 * 5. Type inference
 * 6. Benefits of generics
 */
import java.util.*;

public class GenericsExample {
    public static void main(String[] args) {
        System.out.println("Generics in Java:");
        
        // Generic class example
        System.out.println("\n1. Generic Class:");
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> intBox = new Box<>(123);
        
        System.out.println("String Box: " + stringBox.getContent());
        System.out.println("Integer Box: " + intBox.getContent());
        
        // Generic method example
        System.out.println("\n2. Generic Method:");
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"Hello", "World", "Java"};
        
        System.out.println("Max in intArray: " + findMax(intArray));
        System.out.println("Max in strArray: " + findMax(strArray));
        
        // Bounded type parameters
        System.out.println("\n3. Bounded Type Parameters:");
        NumberBox<Integer> intNumberBox = new NumberBox<>(10);
        NumberBox<Double> doubleNumberBox = new NumberBox<>(15.5);
        
        System.out.println("Integer NumberBox: " + intNumberBox.getContent());
        System.out.println("Double NumberBox: " + doubleNumberBox.getContent());
        System.out.println("Square of Integer: " + intNumberBox.square());
        System.out.println("Square of Double: " + doubleNumberBox.square());
        
        // Wildcards
        System.out.println("\n4. Wildcards:");
        List<Integer> intList = Arrays.asList(1, 2, 3);
        List<Double> doubleList = Arrays.asList(1.1, 2.2, 3.3);
        
        printList(intList);
        printList(doubleList);
        
        // Upper bounded wildcard
        System.out.println("Sum of intList: " + sumOfList(intList));
        System.out.println("Sum of doubleList: " + sumOfList(doubleList));
        
        // Generic interface
        System.out.println("\n5. Generic Interface:");
        Pair<String, Integer> nameAgePair = new OrderedPair<>("Alice", 25);
        Pair<String, String> keyValuePair = new OrderedPair<>("username", "alice123");
        
        System.out.println("Name-Age Pair: " + nameAgePair.getKey() + " = " + nameAgePair.getValue());
        System.out.println("Key-Value Pair: " + keyValuePair.getKey() + " = " + keyValuePair.getValue());
    }
    
    // Generic method with bounded type parameter
    public static <T extends Comparable<T>> T findMax(T[] array) {
        if (array == null || array.length == 0) {
            return null;
        }
        
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    // Method using unbounded wildcard
    public static void printList(List<?> list) {
        for (Object elem : list) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }
    
    // Method using upper bounded wildcard
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum;
    }
}

// Generic class
class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
    
    public void setContent(T content) {
        this.content = content;
    }
}

// Generic class with bounded type parameter
class NumberBox<T extends Number> {
    private T number;
    
    public NumberBox(T number) {
        this.number = number;
    }
    
    public T getContent() {
        return number;
    }
    
    public double square() {
        return number.doubleValue() * number.doubleValue();
    }
}

// Generic interface
interface Pair<K, V> {
    K getKey();
    V getValue();
}

// Generic class implementing generic interface
class OrderedPair<K, V> implements Pair<K, V> {
    private K key;
    private V value;
    
    public OrderedPair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public K getKey() {
        return key;
    }
    
    @Override
    public V getValue() {
        return value;
    }
}