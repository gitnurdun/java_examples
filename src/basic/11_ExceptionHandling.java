/**
 * Exception Handling in Java
 * 
 * This example demonstrates exception handling in Java:
 * 1. try-catch-finally blocks
 * 2. Multiple catch blocks
 * 3. Nested try-catch blocks
 * 4. throw and throws keywords
 * 5. Custom exceptions
 * 6. Checked vs Unchecked exceptions
 * 7. try-with-resources statement (Java 7+)
 */
import java.io.*;
import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("Exception Handling in Java:");
        
        // Basic try-catch
        System.out.println("\n1. Basic try-catch:");
        try {
            int result = 10 / 0;  // This will cause ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
        
        // Multiple catch blocks
        System.out.println("\n2. Multiple catch blocks:");
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);  // ArrayIndexOutOfBoundsException
            int result = 10 / 0;  // This won't be executed
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        }
        
        // Catching multiple exceptions in one block (Java 7+)
        System.out.println("\n3. Multiple exceptions in one catch:");
        try {
            String str = null;
            System.out.println(str.length());  // NullPointerException
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Caught exception: " + e.getClass().getSimpleName());
        }
        
        // try-catch-finally
        System.out.println("\n4. try-catch-finally:");
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[1]);  // Valid access
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }
        
        // Nested try-catch
        System.out.println("\n5. Nested try-catch:");
        try {
            try {
                int[] arr = new int[5];
                arr[5] = 10;  // ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: " + e.getMessage());
                throw e;  // Re-throwing exception
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: " + e.getMessage());
        }
        
        // Using custom exceptions
        System.out.println("\n6. Custom exceptions:");
        try {
            validateAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("Custom exception: " + e.getMessage());
        }
        
        // try-with-resources (Java 7+) - automatically closes resources
        System.out.println("\n7. try-with-resources:");
        try (FileWriter writer = new FileWriter("test.txt");
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            bufferedWriter.write("Hello, World!");
            System.out.println("File written successfully");
        } catch (IOException e) {
            System.out.println("IO Exception: " + e.getMessage());
        } finally {
            // Cleanup code if needed (resources are automatically closed)
            System.out.println("File operations completed");
        }
        
        // Demonstrating throws
        System.out.println("\n8. Demonstrating throws:");
        try {
            readFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        
        // Scanner example with exception handling
        System.out.println("\n9. Scanner with exception handling:");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        try {
            int number = scanner.nextInt();
            System.out.println("You entered: " + number);
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        }
    }
    
    // Method that throws exception
    public static void readFile(String filename) throws IOException {
        FileReader file = new FileReader(filename);
        // This will throw FileNotFoundException if file doesn't exist
    }
    
    // Method that throws custom exception
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
        System.out.println("Valid age: " + age);
    }
}

// Custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}