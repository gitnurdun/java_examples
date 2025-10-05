/**
 * Lambda Expressions and Functional Interfaces in Java
 * 
 * This example demonstrates:
 * 1. Lambda expressions syntax and usage
 * 2. Functional interfaces (@FunctionalInterface)
 * 3. Built-in functional interfaces (Predicate, Function, Consumer, Supplier)
 * 4. Method references
 * 5. Constructor references
 */
import java.util.*;
import java.util.function.*;

public class LambdaExpressions {
    public static void main(String[] args) {
        System.out.println("Lambda Expressions and Functional Interfaces:");
        
        // Basic lambda expression
        System.out.println("\n1. Basic Lambda Expressions:");
        // Without lambda - anonymous class
        Runnable runnable1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class");
            }
        };
        
        // With lambda
        Runnable runnable2 = () -> System.out.println("Hello from lambda");
        
        runnable1.run();
        runnable2.run();
        
        // Lambda with parameters
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> {
            // Block lambda with multiple statements
            System.out.println("Multiplying " + a + " and " + b);
            return a * b;
        };
        
        System.out.println("5 + 3 = " + add.calculate(5, 3));
        System.out.println("5 - 3 = " + subtract.calculate(5, 3));
        System.out.println("5 * 3 = " + multiply.calculate(5, 3));
        
        // Built-in functional interfaces
        System.out.println("\n2. Built-in Functional Interfaces:");
        
        // Predicate - takes one argument, returns boolean
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        
        System.out.println("Is 4 even? " + isEven.test(4));
        System.out.println("Is -3 positive? " + isPositive.test(-3));
        
        // Combining predicates
        Predicate<Integer> isPositiveEven = isEven.and(isPositive);
        System.out.println("Is 4 positive and even? " + isPositiveEven.test(4));
        System.out.println("Is -2 positive and even? " + isPositiveEven.test(-2));
        
        // Function - takes one argument, returns result
        Function<String, Integer> stringLength = str -> str.length();
        Function<Integer, Integer> square = n -> n * n;
        
        System.out.println("Length of 'Hello': " + stringLength.apply("Hello"));
        System.out.println("Square of 5: " + square.apply(5));
        
        // Chaining functions
        Function<String, Integer> lengthSquared = stringLength.andThen(square);
        System.out.println("Length of 'Java' squared: " + lengthSquared.apply("Java"));
        
        // Consumer - takes one argument, returns nothing
        Consumer<String> printer = str -> System.out.println("Printing: " + str);
        Consumer<String> logger = str -> System.out.println("Logging: " + str);
        
        printer.accept("Hello World");
        
        // Chaining consumers
        Consumer<String> printerAndLogger = printer.andThen(logger);
        printerAndLogger.accept("Chained operation");
        
        // Supplier - takes no arguments, returns result
        Supplier<Double> randomSupplier = () -> Math.random();
        Supplier<String> helloSupplier = () -> "Hello from Supplier";
        
        System.out.println("Random value: " + randomSupplier.get());
        System.out.println("Supplier value: " + helloSupplier.get());
        
        // Method references
        System.out.println("\n3. Method References:");
        
        // Static method reference
        Function<Integer, String> intToString = String::valueOf;
        System.out.println("String value of 123: " + intToString.apply(123));
        
        // Instance method reference of a particular object
        String greeting = "Hello";
        Predicate<String> startsWithHello = greeting::startsWith;
        System.out.println("'Hello World' starts with 'Hello': " + startsWithHello.test("Hello World"));
        
        // Instance method reference of an arbitrary object
        Function<String, Integer> strLength = String::length;
        System.out.println("Length of 'Java': " + strLength.apply("Java"));
        
        // Constructor reference
        System.out.println("\n4. Constructor References:");
        Supplier<List<String>> listSupplier = ArrayList::new;
        Function<Integer, List<String>> sizedListSupplier = ArrayList::new;
        
        List<String> list1 = listSupplier.get();
        List<String> list2 = sizedListSupplier.apply(10); // Initial capacity of 10
        
        list1.add("Item 1");
        System.out.println("List from supplier: " + list1);
        System.out.println("Initial capacity of list2: " + list2.size());
    }
}

// Custom functional interface
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}