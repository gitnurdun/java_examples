/**
 * Testing, Logging, and Debugging in Java
 * 
 * This example demonstrates testing, logging, and debugging techniques:
 * 1. Unit testing with JUnit (concepts)
 * 2. Logging frameworks (SLF4J with Logback concepts)
 * 3. Debugging techniques
 * 4. Profiling and monitoring
 * 5. Exception handling best practices
 * 6. Assertions and contracts
 */
import java.util.*;
import java.util.logging.*;
import java.time.*;

// Simple logging example using java.util.logging
class SimpleLogger {
    private static final Logger logger = Logger.getLogger(SimpleLogger.class.getName());
    
    public void performOperation(String operation) {
        logger.info("Starting operation: " + operation);
        
        try {
            // Simulate some work
            if ("fail".equals(operation)) {
                throw new RuntimeException("Operation failed");
            }
            
            logger.fine("Operation completed successfully: " + operation);
        } catch (Exception e) {
            logger.severe("Operation failed: " + operation + " - " + e.getMessage());
            throw e;
        }
    }
}

// Calculator class for testing examples
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public int subtract(int a, int b) {
        return a - b;
    }
    
    public int multiply(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return a * b;
    }
    
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return (double) a / b;
    }
    
    public boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}

// Custom exception for demonstration
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Bank account class for testing exception handling
class BankAccount {
    private double balance;
    private String accountNumber;
    
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds. Balance: " + balance + ", Requested: " + amount);
        }
        balance -= amount;
    }
    
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
}

public class TestingAndDebugging {
    private static final Logger logger = Logger.getLogger(TestingAndDebugging.class.getName());
    
    public static void main(String[] args) {
        System.out.println("Testing, Logging, and Debugging in Java:");
        
        // Logging examples
        System.out.println("\n1. Logging Examples:");
        demonstrateLogging();
        
        // Exception handling best practices
        System.out.println("\n2. Exception Handling Best Practices:");
        demonstrateExceptionHandling();
        
        // Debugging techniques
        System.out.println("\n3. Debugging Techniques:");
        demonstrateDebugging();
        
        // Assertions
        System.out.println("\n4. Assertions:");
        demonstrateAssertions();
        
        // Profiling concepts
        System.out.println("\n5. Profiling and Monitoring:");
        demonstrateProfiling();
        
        // Note about testing frameworks
        System.out.println("\n6. Testing Frameworks:");
        demonstrateTestingConcepts();
    }
    
    public static void demonstrateLogging() {
        System.out.println("Simple logging example:");
        
        // Configure logger level
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.ALL);
        
        SimpleLogger simpleLogger = new SimpleLogger();
        
        // Successful operation
        try {
            simpleLogger.performOperation("data_processing");
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // Failed operation
        try {
            simpleLogger.performOperation("fail");
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // Different log levels
        Logger testLogger = Logger.getLogger("TestLogger");
        testLogger.severe("Severe message");
        testLogger.warning("Warning message");
        testLogger.info("Info message");
        testLogger.fine("Fine message");
        testLogger.finer("Finer message");
    }
    
    public static void demonstrateExceptionHandling() {
        System.out.println("Exception handling best practices:");
        
        BankAccount account = new BankAccount("12345", 1000.0);
        
        // Proper exception handling
        try {
            account.withdraw(1500.0);  // This will throw InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction failed: " + e.getMessage());
            logger.warning("Withdrawal failed: " + e.getMessage());
        }
        
        // Multiple catch blocks
        try {
            account.deposit(-50.0);  // This will throw IllegalArgumentException
            account.withdraw(2000.0);  // This would throw InsufficientFundsException
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Insufficient funds: " + e.getMessage());
        }
        
        // Try-with-resources for automatic resource management
        System.out.println("\nTry-with-resources example:");
        try (Scanner scanner = new Scanner(System.in)) {
            // Use scanner
            // It will be automatically closed
        } catch (Exception e) {
            System.out.println("Exception in try-with-resources: " + e.getMessage());
        }
    }
    
    public static void demonstrateDebugging() {
        System.out.println("Debugging techniques:");
        
        // Using System.out.println for debugging
        int[] numbers = {5, 2, 8, 1, 9, 3};
        System.out.println("Array before sorting: " + Arrays.toString(numbers));
        
        // Simple bubble sort with debug output
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - 1 - i; j++) {
                System.out.println("Comparing " + numbers[j] + " and " + numbers[j+1]);
                if (numbers[j] > numbers[j+1]) {
                    // Swap
                    int temp = numbers[j];
                    numbers[j] = numbers[j+1];
                    numbers[j+1] = temp;
                    System.out.println("Swapped: " + Arrays.toString(numbers));
                }
            }
        }
        
        System.out.println("Array after sorting: " + Arrays.toString(numbers));
        
        // Using assertions for debugging (enable with -ea flag)
        int result = calculateFactorial(5);
        assert result == 120 : "Factorial calculation is incorrect";
        System.out.println("Factorial of 5: " + result);
    }
    
    public static int calculateFactorial(int n) {
        if (n <= 1) return 1;
        return n * calculateFactorial(n - 1);
    }
    
    public static void demonstrateAssertions() {
        System.out.println("Assertions example:");
        System.out.println("Run with -ea flag to enable assertions");
        
        int x = 10;
        int y = 5;
        
        // Precondition assertion
        assert x > 0 : "x should be positive";
        assert y > 0 : "y should be positive";
        
        int result = x / y;
        
        // Postcondition assertion
        assert result >= 0 : "Result should be non-negative";
        
        System.out.println("Division result: " + result);
        
        // Class invariant example
        Calculator calc = new Calculator();
        int addResult = calc.add(5, 3);
        assert addResult == 8 : "Addition is incorrect";
        System.out.println("5 + 3 = " + addResult);
    }
    
    public static void demonstrateProfiling() {
        System.out.println("Profiling and monitoring concepts:");
        
        // Measure execution time
        long startTime = System.nanoTime();
        
        // Simulate some work
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            list.add(i);
        }
        
        // Process the list
        list.stream().filter(n -> n % 2 == 0).count();
        
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        
        System.out.println("Execution time: " + duration + " nanoseconds (" + 
                          (duration / 1_000_000.0) + " milliseconds)");
        
        // Memory usage
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Used memory: " + (usedMemory / 1024 / 1024) + " MB");
    }
    
    public static void demonstrateTestingConcepts() {
        System.out.println("Testing concepts (JUnit-style examples):");
        
        Calculator calc = new Calculator();
        
        // Test cases that would be in JUnit
        System.out.println("Test: 2 + 3 = 5");
        assert calc.add(2, 3) == 5 : "Addition test failed";
        
        System.out.println("Test: 5 - 3 = 2");
        assert calc.subtract(5, 3) == 2 : "Subtraction test failed";
        
        System.out.println("Test: 4 * 3 = 12");
        assert calc.multiply(4, 3) == 12 : "Multiplication test failed";
        
        System.out.println("Test: 10 / 2 = 5.0");
        assert calc.divide(10, 2) == 5.0 : "Division test failed";
        
        System.out.println("Test: 17 is prime");
        assert calc.isPrime(17) : "Prime test failed";
        
        System.out.println("Test: 15 is not prime");
        assert !calc.isPrime(15) : "Non-prime test failed";
        
        System.out.println("\nIn a real project, you would use JUnit:");
        System.out.println("@Test");
        System.out.println("public void testAdd() {");
        System.out.println("    Calculator calc = new Calculator();");
        System.out.println("    assertEquals(5, calc.add(2, 3));");
        System.out.println("}");
        
        System.out.println("\nTesting frameworks to consider:");
        System.out.println("- JUnit 5 (testing framework)");
        System.out.println("- Mockito (mocking framework)");
        System.out.println("- TestNG (alternative to JUnit)");
        System.out.println("- JMH (microbenchmarking)");
    }
}