/**
 * Streams API in Java
 * 
 * This example demonstrates the Streams API in Java:
 * 1. Stream creation from collections, arrays, and other sources
 * 2. Intermediate operations (filter, map, sorted, etc.)
 * 3. Terminal operations (collect, reduce, forEach, etc.)
 * 4. Parallel streams
 * 5. Stream collectors
 * 6. Primitive streams (IntStream, LongStream, DoubleStream)
 */
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class StreamsAPI {
    public static void main(String[] args) {
        System.out.println("Streams API in Java:");
        
        // Creating streams from collections
        System.out.println("\n1. Creating Streams:");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
        
        // Stream from collection
        Stream<String> stream1 = names.stream();
        
        // Stream from array
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};
        Stream<String> stream2 = Arrays.stream(fruits);
        
        // Stream using Stream.of()
        Stream<Integer> stream3 = Stream.of(1, 2, 3, 4, 5);
        
        // Infinite stream
        Stream<Integer> infiniteStream = Stream.iterate(0, n -> n + 2);
        
        System.out.println("First 5 even numbers:");
        infiniteStream.limit(5).forEach(System.out::println);
        
        // Intermediate operations
        System.out.println("\n2. Intermediate Operations:");
        List<Integer> numbers = Arrays.asList(3, 7, 7, 2, 1, 9, 4, 6, 8, 5);
        
        // Filter operation
        System.out.println("Numbers greater than 5:");
        numbers.stream()
               .filter(n -> n > 5)
               .forEach(System.out::println);
        
        // Map operation
        System.out.println("\nSquares of numbers:");
        numbers.stream()
               .map(n -> n * n)
               .forEach(System.out::println);
        
        // Sorted operation
        System.out.println("\nSorted numbers:");
        numbers.stream()
               .sorted()
               .forEach(System.out::println);
        
        // Distinct operation
        System.out.println("\nDistinct numbers:");
        numbers.stream()
               .distinct()
               .forEach(System.out::println);
        
        // Limit and skip operations
        System.out.println("\nFirst 3 numbers:");
        numbers.stream()
               .limit(3)
               .forEach(System.out::println);
        
        System.out.println("\nNumbers after skipping first 3:");
        numbers.stream()
               .skip(3)
               .forEach(System.out::println);
        
        // Terminal operations
        System.out.println("\n3. Terminal Operations:");
        
        // forEach
        System.out.println("Printing all names:");
        names.stream().forEach(System.out::println);
        
        // collect - to list
        System.out.println("\nNames with length > 4:");
        List<String> longNames = names.stream()
                                      .filter(name -> name.length() > 4)
                                      .collect(Collectors.toList());
        System.out.println(longNames);
        
        // collect - to set
        System.out.println("\nUnique lengths of names:");
        Set<Integer> nameLengths = names.stream()
                                        .map(String::length)
                                        .collect(Collectors.toSet());
        System.out.println(nameLengths);
        
        // collect - to map
        System.out.println("\nName to length mapping:");
        Map<String, Integer> nameToLength = names.stream()
                                                 .collect(Collectors.toMap(
                                                     name -> name,
                                                     String::length
                                                 ));
        nameToLength.forEach((name, length) -> 
            System.out.println(name + " = " + length));
        
        // reduce
        System.out.println("\nSum of numbers:");
        Optional<Integer> sum = numbers.stream().reduce((a, b) -> a + b);
        if (sum.isPresent()) {
            System.out.println("Sum: " + sum.get());
        }
        
        // reduce with identity
        int product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);
        
        // count
        long count = numbers.stream().count();
        System.out.println("Count of numbers: " + count);
        
        // min and max
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        if (min.isPresent()) System.out.println("Minimum: " + min.get());
        if (max.isPresent()) System.out.println("Maximum: " + max.get());
        
        // anyMatch, allMatch, noneMatch
        boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        boolean noNegative = numbers.stream().noneMatch(n -> n < 0);
        
        System.out.println("Has even number: " + hasEven);
        System.out.println("All positive: " + allPositive);
        System.out.println("No negative: " + noNegative);
        
        // Primitive streams
        System.out.println("\n4. Primitive Streams:");
        int[] intArray = {1, 2, 3, 4, 5};
        
        // IntStream
        int sumOfSquares = Arrays.stream(intArray)
                                 .map(n -> n * n)
                                 .sum();
        System.out.println("Sum of squares: " + sumOfSquares);
        
        // DoubleStream
        double[] doubleArray = {1.1, 2.2, 3.3, 4.4, 5.5};
        OptionalDouble average = Arrays.stream(doubleArray).average();
        if (average.isPresent()) {
            System.out.println("Average: " + average.getAsDouble());
        }
        
        // Parallel streams
        System.out.println("\n5. Parallel Streams:");
        List<Integer> largeList = IntStream.range(1, 1000000)
                                          .boxed()
                                          .collect(Collectors.toList());
        
        // Sequential stream
        long startTime = System.currentTimeMillis();
        int sequentialSum = largeList.stream()
                                     .mapToInt(Integer::intValue)
                                     .sum();
        long endTime = System.currentTimeMillis();
        System.out.println("Sequential sum: " + sequentialSum + 
                          " (Time: " + (endTime - startTime) + "ms)");
        
        // Parallel stream
        startTime = System.currentTimeMillis();
        int parallelSum = largeList.parallelStream()
                                   .mapToInt(Integer::intValue)
                                   .sum();
        endTime = System.currentTimeMillis();
        System.out.println("Parallel sum: " + parallelSum + 
                          " (Time: " + (endTime - startTime) + "ms)");
    }
}