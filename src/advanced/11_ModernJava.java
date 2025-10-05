/**
 * Java 8+ Features and Modern Java Practices
 * 
 * This example demonstrates modern Java features:
 * 1. Optional class
 * 2. CompletableFuture for asynchronous programming
 * 3. New Date and Time API (java.time)
 * 4. Default and static methods in interfaces
 * 5. Method references
 * 6. New String methods
 * 7. Process API improvements
 */
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class ModernJavaFeatures {
    public static void main(String[] args) {
        System.out.println("Modern Java Features:");
        
        // Optional class
        System.out.println("\n1. Optional Class:");
        optionalExample();
        
        // CompletableFuture
        System.out.println("\n2. CompletableFuture:");
        completableFutureExample();
        
        // New Date and Time API
        System.out.println("\n3. New Date and Time API:");
        dateTimeExample();
        
        // Default and static methods in interfaces
        System.out.println("\n4. Default and Static Methods in Interfaces:");
        interfaceMethodsExample();
        
        // New String methods
        System.out.println("\n5. New String Methods:");
        stringMethodsExample();
        
        // Process API improvements
        System.out.println("\n6. Process API Improvements:");
        processApiExample();
    }
    
    public static void optionalExample() {
        // Creating Optional instances
        Optional<String> optional1 = Optional.empty();
        Optional<String> optional2 = Optional.of("Hello");
        Optional<String> optional3 = Optional.ofNullable(null);
        Optional<String> optional4 = Optional.ofNullable("World");
        
        // Checking if value is present
        System.out.println("optional1 present: " + optional1.isPresent()); // false
        System.out.println("optional2 present: " + optional2.isPresent()); // true
        
        // Getting values
        if (optional2.isPresent()) {
            System.out.println("optional2 value: " + optional2.get());
        }
        
        // Using orElse
        String value1 = optional3.orElse("Default Value");
        System.out.println("optional3 orElse: " + value1);
        
        // Using orElseGet
        String value2 = optional3.orElseGet(() -> "Generated Default");
        System.out.println("optional3 orElseGet: " + value2);
        
        // Using orElseThrow
        try {
            String value3 = optional1.orElseThrow(() -> new RuntimeException("Value not present"));
        } catch (RuntimeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        
        // Using ifPresent
        optional2.ifPresent(s -> System.out.println("Value is present: " + s));
        
        // Using filter
        Optional<Integer> optionalNumber = Optional.of(10);
        optionalNumber.filter(n -> n > 5)
                     .ifPresent(n -> System.out.println("Number > 5: " + n));
        
        // Using map
        Optional<String> optionalString = Optional.of("hello");
        Optional<String> upperCase = optionalString.map(String::toUpperCase);
        upperCase.ifPresent(s -> System.out.println("Uppercase: " + s));
        
        // Using flatMap
        Optional<Optional<String>> optionalOptional = Optional.of(Optional.of("nested"));
        Optional<String> flattened = optionalOptional.flatMap(o -> o);
        flattened.ifPresent(s -> System.out.println("Flattened: " + s));
    }
    
    public static void completableFutureExample() {
        System.out.println("Creating CompletableFuture examples...");
        
        // Creating completed CompletableFuture
        CompletableFuture<String> completedFuture = CompletableFuture.completedFuture("Hello");
        System.out.println("Completed future: " + completedFuture.join());
        
        // Creating CompletableFuture with supplyAsync
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000); // Simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Async Result";
        });
        
        // Using thenApply for transformation
        CompletableFuture<String> transformedFuture = future.thenApply(String::toUpperCase);
        
        // Using thenAccept for consuming result
        CompletableFuture<Void> consumedFuture = transformedFuture.thenAccept(
            result -> System.out.println("Consumed result: " + result));
        
        // Wait for completion
        consumedFuture.join();
        
        // Combining CompletableFutures
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> "Hello");
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> "World");
        
        CompletableFuture<String> combinedFuture = future1.thenCombine(
            future2, (s1, s2) -> s1 + " " + s2);
        
        System.out.println("Combined result: " + combinedFuture.join());
        
        // Exception handling
        CompletableFuture<String> failingFuture = CompletableFuture.supplyAsync(() -> {
            throw new RuntimeException("Something went wrong");
        });
        
        CompletableFuture<String> handledFuture = failingFuture.exceptionally(
            throwable -> "Recovery value");
        
        System.out.println("Handled exception: " + handledFuture.join());
    }
    
    public static void dateTimeExample() {
        // Current date and time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current date/time: " + now);
        
        // Creating specific dates
        LocalDate date = LocalDate.of(2023, Month.JANUARY, 15);
        LocalTime time = LocalTime.of(14, 30, 45);
        LocalDateTime dateTime = LocalDateTime.of(date, time);
        
        System.out.println("Specific date/time: " + dateTime);
        
        // Parsing dates
        LocalDate parsedDate = LocalDate.parse("2023-12-25");
        LocalTime parsedTime = LocalTime.parse("09:30:15");
        
        System.out.println("Parsed date: " + parsedDate);
        System.out.println("Parsed time: " + parsedTime);
        
        // Date arithmetic
        LocalDate futureDate = date.plusDays(30);
        LocalDate pastDate = date.minusMonths(2);
        
        System.out.println("30 days after " + date + ": " + futureDate);
        System.out.println("2 months before " + date + ": " + pastDate);
        
        // Formatting dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String formattedDate = date.format(formatter);
        System.out.println("Formatted date: " + formattedDate);
        
        // Working with time zones
        ZonedDateTime utcTime = ZonedDateTime.now(ZoneId.of("UTC"));
        ZonedDateTime nyTime = utcTime.withZoneSameInstant(ZoneId.of("America/New_York"));
        
        System.out.println("UTC time: " + utcTime);
        System.out.println("New York time: " + nyTime);
        
        // Period and Duration
        Period period = Period.between(date, futureDate);
        Duration duration = Duration.between(time, parsedTime);
        
        System.out.println("Period between dates: " + period.getDays() + " days");
        System.out.println("Duration between times: " + duration.getSeconds() + " seconds");
    }
    
    public static void interfaceMethodsExample() {
        // Using default method
        MyInterface impl = new MyInterfaceImpl();
        impl.defaultMethod();
        
        // Using static method
        MyInterface.staticMethod();
        
        // Abstract method
        impl.abstractMethod();
    }
    
    public static void stringMethodsExample() {
        // String.join
        List<String> words = Arrays.asList("Java", "is", "awesome");
        String joined = String.join(" ", words);
        System.out.println("Joined string: " + joined);
        
        // New methods in Java 11+
        String text = "  Hello World  ";
        System.out.println("Original: '" + text + "'");
        System.out.println("Strip: '" + text.strip() + "'");
        System.out.println("Strip leading: '" + text.stripLeading() + "'");
        System.out.println("Strip trailing: '" + text.stripTrailing() + "'");
        
        // isBlank method
        System.out.println("Is blank '': " + "".isBlank());
        System.out.println("Is blank '  ': " + "  ".isBlank());
        
        // lines method
        String multiline = "Line 1\nLine 2\nLine 3";
        System.out.println("Lines:");
        multiline.lines().forEach(System.out::println);
        
        // repeat method
        String repeated = "Java ".repeat(3);
        System.out.println("Repeated: " + repeated);
    }
    
    public static void processApiExample() {
        System.out.println("Process API improvements:");
        
        // Get current process
        ProcessHandle current = ProcessHandle.current();
        ProcessHandle.Info info = current.info();
        
        System.out.println("Current process ID: " + current.pid());
        info.command().ifPresent(cmd -> System.out.println("Command: " + cmd));
        info.startInstant().ifPresent(start -> System.out.println("Start time: " + start));
        
        // Note: For security reasons, we won't actually start external processes
        // in this example, but here's how you would do it:
        System.out.println("To start a process:");
        System.out.println("ProcessBuilder pb = new ProcessBuilder(\"ls\", \"-l\");");
        System.out.println("Process process = pb.start();");
    }
}

// Interface with default and static methods
interface MyInterface {
    // Abstract method
    void abstractMethod();
    
    // Default method
    default void defaultMethod() {
        System.out.println("Default method implementation");
    }
    
    // Static method
    static void staticMethod() {
        System.out.println("Static method in interface");
    }
}

// Implementation class
class MyInterfaceImpl implements MyInterface {
    @Override
    public void abstractMethod() {
        System.out.println("Abstract method implementation");
    }
}