/**
 * Variables and Data Types in Java
 * 
 * This example demonstrates the different data types available in Java:
 * 1. Primitive data types (int, double, char, boolean, etc.)
 * 2. Reference data types (String, Arrays)
 * 3. Variable declaration and initialization
 * 4. Constants using final keyword
 */
public class VariablesAndDataTypes {
    public static void main(String[] args) {
        // Primitive data types
        
        // Integer types
        byte myByte = 100;           // 8-bit signed integer (-128 to 127)
        short myShort = 5000;        // 16-bit signed integer (-32,768 to 32,767)
        int myInt = 100000;          // 32-bit signed integer (default for integers)
        long myLong = 15000000000L;  // 64-bit signed integer (suffix L for long)
        
        // Floating point types
        float myFloat = 5.75f;       // 32-bit floating point (suffix f for float)
        double myDouble = 19.99d;    // 64-bit floating point (suffix d for double, optional)
        
        // Character type
        char myChar = 'A';           // 16-bit Unicode character
        char myUnicodeChar = '\u0041'; // Unicode for 'A'
        
        // Boolean type
        boolean myBoolean = true;    // true or false
        
        // Reference data types
        String myString = "Hello";   // String is a class, not a primitive type
        
        // Printing values
        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("Unicode char: " + myUnicodeChar);
        System.out.println("boolean: " + myBoolean);
        System.out.println("String: " + myString);
        
        // Constants using final keyword
        final int MY_CONSTANT = 100;
        System.out.println("Constant value: " + MY_CONSTANT);
        // MY_CONSTANT = 200; // This would cause a compilation error
        
        // Type conversion (casting)
        // Widening casting (automatic) - converting smaller type to larger type
        int myInt2 = 9;
        double myDouble2 = myInt2; // Automatic casting: int to double
        System.out.println("Int to Double: " + myDouble2);
        
        // Narrowing casting (manual) - converting larger type to smaller type
        double myDouble3 = 9.78d;
        int myInt3 = (int) myDouble3; // Manual casting: double to int
        System.out.println("Double to Int: " + myInt3);
    }
}