/**
 * Operators in Java
 * 
 * This example demonstrates various operators in Java:
 * 1. Arithmetic operators (+, -, *, /, %, ++, --)
 * 2. Assignment operators (=, +=, -=, *=, /=, %=)
 * 3. Comparison operators (==, !=, >, <, >=, <=)
 * 4. Logical operators (&&, ||, !)
 * 5. Bitwise operators (&, |, ^, ~, <<, >>, >>>)
 * 6. Ternary operator (condition ? value1 : value2)
 */
public class Operators {
    public static void main(String[] args) {
        // Arithmetic operators
        int a = 10;
        int b = 5;
        
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));  // Addition
        System.out.println("a - b = " + (a - b));  // Subtraction
        System.out.println("a * b = " + (a * b));  // Multiplication
        System.out.println("a / b = " + (a / b));  // Division
        System.out.println("a % b = " + (a % b));  // Modulus (remainder)
        
        // Increment and decrement operators
        int x = 5;
        System.out.println("\nIncrement/Decrement Operators:");
        System.out.println("x++ (post-increment): " + (x++)); // Use current value, then increment
        System.out.println("x after post-increment: " + x);
        
        int y = 5;
        System.out.println("++y (pre-increment): " + (++y));  // Increment first, then use value
        System.out.println("y after pre-increment: " + y);
        
        // Assignment operators
        int c = 20;
        System.out.println("\nAssignment Operators:");
        System.out.println("c = " + c);
        c += 5;  // Equivalent to c = c + 5
        System.out.println("c += 5: " + c);
        c -= 3;  // Equivalent to c = c - 3
        System.out.println("c -= 3: " + c);
        c *= 2;  // Equivalent to c = c * 2
        System.out.println("c *= 2: " + c);
        c /= 4;  // Equivalent to c = c / 4
        System.out.println("c /= 4: " + c);
        c %= 3;  // Equivalent to c = c % 3
        System.out.println("c %= 3: " + c);
        
        // Comparison operators
        int p = 10, q = 20;
        System.out.println("\nComparison Operators:");
        System.out.println("p == q: " + (p == q));  // Equal to
        System.out.println("p != q: " + (p != q));  // Not equal to
        System.out.println("p > q: " + (p > q));    // Greater than
        System.out.println("p < q: " + (p < q));    // Less than
        System.out.println("p >= q: " + (p >= q));  // Greater than or equal to
        System.out.println("p <= q: " + (p <= q));  // Less than or equal to
        
        // Logical operators
        boolean bool1 = true, bool2 = false;
        System.out.println("\nLogical Operators:");
        System.out.println("bool1 && bool2 (AND): " + (bool1 && bool2));  // Logical AND
        System.out.println("bool1 || bool2 (OR): " + (bool1 || bool2));   // Logical OR
        System.out.println("!bool1 (NOT): " + (!bool1));                  // Logical NOT
        
        // Bitwise operators
        int m = 5;  // Binary: 101
        int n = 3;  // Binary: 011
        System.out.println("\nBitwise Operators:");
        System.out.println("m & n (AND): " + (m & n));    // Bitwise AND: 001 = 1
        System.out.println("m | n (OR): " + (m | n));     // Bitwise OR: 111 = 7
        System.out.println("m ^ n (XOR): " + (m ^ n));    // Bitwise XOR: 110 = 6
        System.out.println("~m (NOT): " + (~m));          // Bitwise NOT: 1111111111111010 = -6 (two's complement)
        System.out.println("m << 1 (Left shift): " + (m << 1));   // Left shift: 1010 = 10
        System.out.println("m >> 1 (Right shift): " + (m >> 1));  // Right shift: 010 = 2
        
        // Ternary operator
        int age = 18;
        String result = (age >= 18) ? "Adult" : "Minor";
        System.out.println("\nTernary Operator:");
        System.out.println("Age " + age + " is: " + result);
    }
}