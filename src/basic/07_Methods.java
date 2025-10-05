/**
 * Methods in Java
 * 
 * This example demonstrates methods in Java:
 * 1. Method declaration and definition
 * 2. Method parameters and return values
 * 3. Method overloading
 * 4. Variable arguments (varargs)
 * 5. Recursion
 * 6. Method scope and lifetime
 */
public class MethodsExample {
    
    // Main method - entry point of the program
    public static void main(String[] args) {
        System.out.println("Methods in Java:");
        
        // Calling methods with no parameters and no return value
        printWelcomeMessage();
        
        // Calling methods with parameters and no return value
        printMessage("Hello from method with parameter!");
        
        // Calling methods with parameters and return value
        int sum = add(10, 20);
        System.out.println("Sum: " + sum);
        
        // Method overloading
        System.out.println("\nMethod Overloading:");
        System.out.println("add(5, 3): " + add(5, 3));
        System.out.println("add(5.5, 3.2): " + add(5.5, 3.2));
        System.out.println("add(5, 3, 2): " + add(5, 3, 2));
        
        // Variable arguments (varargs)
        System.out.println("\nVariable Arguments (Varargs):");
        System.out.println("Sum of 1, 2, 3, 4, 5: " + sum(1, 2, 3, 4, 5));
        System.out.println("Sum of 10, 20: " + sum(10, 20));
        
        // Recursion
        System.out.println("\nRecursion:");
        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Fibonacci of 7: " + fibonacci(7));
        
        // Method scope
        System.out.println("\nMethod Scope:");
        int x = 100; // Local variable in main method
        System.out.println("Value of x in main: " + x);
        demonstrateScope();
        System.out.println("Value of x in main after method call: " + x);
    }
    
    // Method with no parameters and no return value
    public static void printWelcomeMessage() {
        System.out.println("Welcome to Java Methods!");
    }
    
    // Method with parameter and no return value
    public static void printMessage(String message) {
        System.out.println("Message: " + message);
    }
    
    // Method with parameters and return value
    public static int add(int a, int b) {
        return a + b;
    }
    
    // Method overloading - same method name, different parameters
    public static double add(double a, double b) {
        return a + b;
    }
    
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // Variable arguments (varargs) - method can accept variable number of arguments
    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
    
    // Recursion - method calling itself
    public static int factorial(int n) {
        // Base case
        if (n == 0 || n == 1) {
            return 1;
        }
        // Recursive case
        return n * factorial(n - 1);
    }
    
    // Another recursion example
    public static int fibonacci(int n) {
        // Base cases
        if (n <= 1) {
            return n;
        }
        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    // Method to demonstrate scope
    public static void demonstrateScope() {
        int x = 200; // Local variable, different from x in main
        System.out.println("Value of x in demonstrateScope: " + x);
        // x in main is not affected by this x
    }
}