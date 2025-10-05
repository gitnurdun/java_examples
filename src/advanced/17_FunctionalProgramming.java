/**
 * Functional Programming Patterns in Java
 * 
 * This example demonstrates functional programming patterns:
 * 1. Higher-order functions
 * 2. Function composition
 * 3. Currying
 * 4. Monads (Optional, Stream)
 * 5. Functional data structures
 * 6. Immutability
 * 7. Reactive programming concepts
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

// Immutable data class
final class Person {
    private final String name;
    private final int age;
    private final String email;
    
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getEmail() { return email; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age &&
               Objects.equals(name, person.name) &&
               Objects.equals(email, person.email);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, age, email);
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", email='" + email + "'}";
    }
}

// Functional interface for higher-order functions
@FunctionalInterface
interface Function2<T, U, R> {
    R apply(T t, U u);
    
    default <V> Function2<T, U, V> andThen(Function<? super R, ? extends V> after) {
        return (T t, U u) -> after.apply(apply(t, u));
    }
}

// Curried function interface
@FunctionalInterface
interface CurryFunction<T, U, R> {
    Function<T, Function<U, R>> curry();
}

public class FunctionalProgramming {
    public static void main(String[] args) {
        System.out.println("Functional Programming Patterns in Java:");
        
        // Higher-order functions
        System.out.println("\n1. Higher-Order Functions:");
        demonstrateHigherOrderFunctions();
        
        // Function composition
        System.out.println("\n2. Function Composition:");
        demonstrateFunctionComposition();
        
        // Currying
        System.out.println("\n3. Currying:");
        demonstrateCurrying();
        
        // Monads (Optional)
        System.out.println("\n4. Monads - Optional:");
        demonstrateOptionalMonad();
        
        // Monads (Stream)
        System.out.println("\n5. Monads - Stream:");
        demonstrateStreamMonad();
        
        // Functional data structures
        System.out.println("\n6. Functional Data Structures:");
        demonstrateFunctionalDataStructures();
        
        // Immutability
        System.out.println("\n7. Immutability:");
        demonstrateImmutability();
        
        // Reactive programming concepts
        System.out.println("\n8. Reactive Programming Concepts:");
        demonstrateReactiveConcepts();
    }
    
    public static void demonstrateHigherOrderFunctions() {
        System.out.println("Higher-order functions examples:");
        
        // Function that takes a function as parameter
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> doubled = transformList(numbers, n -> n * 2);
        System.out.println("Doubled numbers: " + doubled);
        
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<Integer> nameLengths = transformList(names, String::length);
        System.out.println("Name lengths: " + nameLengths);
        
        // Function that returns a function
        Function<Integer, Function<Integer, Integer>> multiplyBy = x -> y -> x * y;
        Function<Integer, Integer> multiplyBy5 = multiplyBy.apply(5);
        int result = multiplyBy5.apply(3);
        System.out.println("5 * 3 = " + result);
        
        // Function composition with custom interface
        Function2<Integer, Integer, Integer> add = (a, b) -> a + b;
        Function2<Integer, Integer, Integer> multiply = (a, b) -> a * b;
        
        Function2<Integer, Integer, Integer> addThenMultiply = 
            add.andThen(sum -> multiply.apply(sum, 2));
        
        int composedResult = addThenMultiply.apply(3, 4);  // (3 + 4) * 2 = 14
        System.out.println("(3 + 4) * 2 = " + composedResult);
    }
    
    public static <T, R> List<R> transformList(List<T> list, Function<T, R> transformer) {
        return list.stream().map(transformer).collect(Collectors.toList());
    }
    
    public static void demonstrateFunctionComposition() {
        System.out.println("Function composition examples:");
        
        // Simple composition
        Function<String, String> trim = String::trim;
        Function<String, String> toUpperCase = String::toUpperCase;
        Function<String, String> addPrefix = s -> "PREFIX: " + s;
        
        Function<String, String> composed = trim
            .andThen(toUpperCase)
            .andThen(addPrefix);
        
        String result = composed.apply("  hello world  ");
        System.out.println("Composed function result: " + result);
        
        // Reverse composition
        Function<String, String> reversed = addPrefix
            .compose(toUpperCase)
            .compose(trim);
        
        String reversedResult = reversed.apply("  hello world  ");
        System.out.println("Reversed composition result: " + reversedResult);
        
        // Predicate composition
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        
        Predicate<Integer> isPositiveEven = isEven.and(isPositive);
        Predicate<Integer> isNegativeOrOdd = isPositiveEven.negate();
        
        System.out.println("Is 4 positive and even? " + isPositiveEven.test(4));
        System.out.println("Is -3 negative or odd? " + isNegativeOrOdd.test(-3));
    }
    
    public static void demonstrateCurrying() {
        System.out.println("Currying examples:");
        
        // Non-curried function
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("Non-curried add(3, 5): " + add.apply(3, 5));
        
        // Curried function
        Function<Integer, Function<Integer, Integer>> curriedAdd = a -> b -> a + b;
        Function<Integer, Integer> add3 = curriedAdd.apply(3);
        int result = add3.apply(5);
        System.out.println("Curried add(3)(5): " + result);
        
        // More complex currying
        Function<Integer, Function<Integer, Function<Integer, Integer>>> curriedMultiply = 
            x -> y -> z -> x * y * z;
        
        int multiplyResult = curriedMultiply
            .apply(2)
            .apply(3)
            .apply(4);
        System.out.println("Curried multiply(2)(3)(4): " + multiplyResult);
        
        // Partial application
        Function<Integer, Function<Integer, Integer>> multiplyBy2And = 
            curriedMultiply.apply(2);
        Function<Integer, Integer> multiplyBy2And3 = multiplyBy2And.apply(3);
        int partialResult = multiplyBy2And3.apply(4);
        System.out.println("Partial application result: " + partialResult);
    }
    
    public static void demonstrateOptionalMonad() {
        System.out.println("Optional monad examples:");
        
        // Creating Optional instances
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        
        // Map operation
        Optional<String> upperCase = present.map(String::toUpperCase);
        System.out.println("Upper case: " + upperCase.orElse("N/A"));
        
        // FlatMap operation
        Optional<Optional<String>> nested = Optional.of(Optional.of("Nested"));
        Optional<String> flattened = nested.flatMap(Function.identity());
        System.out.println("Flattened: " + flattened.orElse("N/A"));
        
        // Filter operation
        Optional<Integer> number = Optional.of(10);
        Optional<Integer> filtered = number.filter(n -> n > 5);
        System.out.println("Filtered (>5): " + filtered.orElse(-1));
        
        // Chaining operations
        Optional<String> result = Optional.of("  Hello World  ")
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .map(String::toUpperCase);
        System.out.println("Chained operations: " + result.orElse("Empty"));
        
        // Handling absence
        Optional<String> absent = Optional.ofNullable(null);
        String finalResult = absent
            .map(String::toLowerCase)
            .orElse("Default Value");
        System.out.println("With default: " + finalResult);
    }
    
    public static void demonstrateStreamMonad() {
        System.out.println("Stream monad examples:");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Map operation
        List<Integer> squared = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared numbers: " + squared);
        
        // Filter operation
        List<Integer> even = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + even);
        
        // FlatMap operation
        List<List<Integer>> listOfLists = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(3, 4),
            Arrays.asList(5, 6)
        );
        
        List<Integer> flattened = listOfLists.stream()
            .flatMap(List::stream)
            .collect(Collectors.toList());
        System.out.println("Flattened lists: " + flattened);
        
        // Chaining operations
        List<String> result = numbers.stream()
            .filter(n -> n > 3)
            .map(n -> n * n)
            .filter(n -> n % 2 == 0)
            .map(n -> "Number: " + n)
            .collect(Collectors.toList());
        System.out.println("Chained operations: " + result);
        
        // Reduction operations
        Optional<Integer> sum = numbers.stream().reduce(Integer::sum);
        System.out.println("Sum: " + sum.orElse(0));
        
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
    }
    
    public static void demonstrateFunctionalDataStructures() {
        System.out.println("Functional data structures:");
        
        // Immutable list operations
        List<String> originalList = Arrays.asList("A", "B", "C");
        System.out.println("Original list: " + originalList);
        
        // Creating new list instead of modifying
        List<String> newList = Stream.concat(
            originalList.stream(),
            Stream.of("D", "E")
        ).collect(Collectors.toList());
        
        System.out.println("New list: " + newList);
        System.out.println("Original unchanged: " + originalList);
        
        // Immutable map operations
        Map<String, Integer> originalMap = Map.of("A", 1, "B", 2, "C", 3);
        System.out.println("Original map: " + originalMap);
        
        Map<String, Integer> newMap = Stream.concat(
            originalMap.entrySet().stream(),
            Stream.of(new AbstractMap.SimpleEntry<>("D", 4))
        ).collect(Collectors.toMap(
            Map.Entry::getKey,
            Map.Entry::getValue
        ));
        
        System.out.println("New map: " + newMap);
        System.out.println("Original unchanged: " + originalMap);
    }
    
    public static void demonstrateImmutability() {
        System.out.println("Immutability examples:");
        
        // Creating immutable objects
        Person person = new Person("Alice", 30, "alice@example.com");
        System.out.println("Person: " + person);
        
        // With method to create modified version
        Person olderPerson = new Person(
            person.getName(),
            person.getAge() + 1,
            person.getEmail()
        );
        
        System.out.println("Original person: " + person);
        System.out.println("Modified person: " + olderPerson);
        
        // Using Builder pattern for complex objects
        Person.Builder builder = new Person.Builder();
        Person builtPerson = builder
            .setName("Bob")
            .setAge(25)
            .setEmail("bob@example.com")
            .build();
        
        System.out.println("Built person: " + builtPerson);
        
        // Collections.unmodifiable* methods
        List<String> mutableList = new ArrayList<>(Arrays.asList("A", "B", "C"));
        List<String> immutableList = Collections.unmodifiableList(mutableList);
        System.out.println("Immutable list: " + immutableList);
        
        // This would throw UnsupportedOperationException:
        // immutableList.add("D");
    }
    
    public static void demonstrateReactiveConcepts() {
        System.out.println("Reactive programming concepts:");
        
        // Simulating reactive streams with CompletableFuture
        System.out.println("CompletableFuture as reactive concept:");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return "Result 1";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            sleep(1500);
            return "Result 2";
        });
        
        // Combining futures
        CompletableFuture<String> combined = future1.thenCombine(
            future2,
            (result1, result2) -> result1 + " + " + result2
        );
        
        // Handling result
        combined.thenAccept(result -> 
            System.out.println("Combined result: " + result)
        );
        
        // Exception handling
        CompletableFuture<String> failingFuture = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            throw new RuntimeException("Something went wrong");
        });
        
        failingFuture.exceptionally(throwable -> 
            "Recovery value: " + throwable.getMessage()
        ).thenAccept(result -> 
            System.out.println("Handled exception: " + result)
        );
        
        // Wait for completion
        sleep(3000);
        
        System.out.println("\nReactive principles:");
        System.out.println("1. Declarative programming");
        System.out.println("2. Asynchronous data streams");
        System.out.println("3. Non-blocking operations");
        System.out.println("4. Backpressure handling");
        System.out.println("5. Functional composition");
        
        System.out.println("\nLibraries for reactive programming:");
        System.out.println("- Project Reactor (Spring WebFlux)");
        System.out.println("- RxJava");
        System.out.println("- Akka Streams");
    }
    
    private static void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

// Builder pattern for immutable objects
class PersonBuilder {
    private String name;
    private int age;
    private String email;
    
    public PersonBuilder setName(String name) {
        this.name = name;
        return this;
    }
    
    public PersonBuilder setAge(int age) {
        this.age = age;
        return this;
    }
    
    public PersonBuilder setEmail(String email) {
        this.email = email;
        return this;
    }
    
    public Person build() {
        return new Person(name, age, email);
    }
}