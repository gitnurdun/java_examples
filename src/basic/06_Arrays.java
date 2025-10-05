/**
 * Arrays in Java
 * 
 * This example demonstrates arrays in Java:
 * 1. Declaration and initialization of arrays
 * 2. Accessing array elements
 * 3. Array length
 * 4. Multidimensional arrays
 * 5. Array methods and operations
 * 6. Enhanced for loop with arrays
 */
public class ArraysExample {
    public static void main(String[] args) {
        // Declaration and initialization of arrays
        // Method 1: Declare then initialize
        int[] numbers1;
        numbers1 = new int[5]; // Creates array of size 5 with default values (0 for int)
        
        // Method 2: Declare and initialize in one line
        int[] numbers2 = new int[5];
        
        // Method 3: Initialize with values
        int[] numbers3 = {10, 20, 30, 40, 50};
        
        // Method 4: Using new keyword with values
        int[] numbers4 = new int[]{1, 2, 3, 4, 5};
        
        // Accessing array elements
        System.out.println("Accessing array elements:");
        numbers1[0] = 100; // Assigning value to first element
        numbers1[1] = 200; // Assigning value to second element
        System.out.println("First element: " + numbers1[0]);
        System.out.println("Second element: " + numbers1[1]);
        
        // Array length
        System.out.println("\nArray length:");
        System.out.println("Length of numbers3: " + numbers3.length);
        
        // Printing all elements using traditional for loop
        System.out.println("\nPrinting elements using for loop:");
        for (int i = 0; i < numbers3.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers3[i]);
        }
        
        // Printing all elements using enhanced for loop
        System.out.println("\nPrinting elements using enhanced for loop:");
        for (int num : numbers3) {
            System.out.println("Element: " + num);
        }
        
        // Copying arrays
        System.out.println("\nCopying arrays:");
        int[] source = {1, 2, 3, 4, 5};
        int[] destination = new int[source.length];
        
        // Method 1: Using loop
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
        System.out.println("Copied array using loop: ");
        for (int num : destination) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // Method 2: Using System.arraycopy()
        int[] destination2 = new int[source.length];
        System.arraycopy(source, 0, destination2, 0, source.length);
        System.out.println("Copied array using System.arraycopy(): ");
        for (int num : destination2) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // Multidimensional arrays
        System.out.println("\nMultidimensional arrays:");
        // 2D array declaration and initialization
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // Accessing elements in 2D array
        System.out.println("Element at [1][2]: " + matrix[1][2]); // Should be 6
        
        // Printing 2D array
        System.out.println("2D Array elements:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // New line after each row
        }
        
        // Jagged arrays (arrays with different column sizes)
        System.out.println("\nJagged arrays:");
        int[][] jagged = {
            {1, 2, 3, 4},
            {5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Jagged array elements:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
        
        // 3D array
        System.out.println("\n3D array:");
        int[][][] threeD = {
            {{1, 2}, {3, 4}},
            {{5, 6}, {7, 8}}
        };
        
        System.out.println("3D Array elements:");
        for (int i = 0; i < threeD.length; i++) {
            for (int j = 0; j < threeD[i].length; j++) {
                for (int k = 0; k < threeD[i][j].length; k++) {
                    System.out.print(threeD[i][j][k] + " ");
                }
                System.out.print("| ");
            }
            System.out.println();
        }
    }
}