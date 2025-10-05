/**
 * Control Structures - Loops in Java
 * 
 * This example demonstrates different types of loops in Java:
 * 1. for loop
 * 2. while loop
 * 3. do-while loop
 * 4. Enhanced for loop (for-each)
 * 5. Nested loops
 * 6. Loop control statements (break, continue)
 */
public class Loops {
    public static void main(String[] args) {
        // for loop
        System.out.println("for loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration " + i);
        }
        
        // while loop
        System.out.println("\nwhile loop:");
        int j = 1;
        while (j <= 5) {
            System.out.println("While iteration " + j);
            j++;
        }
        
        // do-while loop
        System.out.println("\ndo-while loop:");
        int k = 1;
        do {
            System.out.println("Do-while iteration " + k);
            k++;
        } while (k <= 5);
        
        // Enhanced for loop (for-each)
        System.out.println("\nEnhanced for loop (for-each):");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }
        
        // Nested loops
        System.out.println("\nNested loops:");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print("(" + row + "," + col + ") ");
            }
            System.out.println(); // New line after each row
        }
        
        // Loop control statements - break
        System.out.println("\nUsing break statement:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break; // Exit the loop when i equals 5
            }
            System.out.println("Break example: " + i);
        }
        
        // Loop control statements - continue
        System.out.println("\nUsing continue statement:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; // Skip the rest of the loop body when i equals 5
            }
            System.out.println("Continue example: " + i);
        }
        
        // Infinite loop with break condition
        System.out.println("\nInfinite loop with break:");
        int counter = 0;
        while (true) {
            counter++;
            if (counter > 3) {
                break;
            }
            System.out.println("Infinite loop iteration: " + counter);
        }
        
        // Labeled break and continue
        System.out.println("\nLabeled break:");
        outerLoop: for (int i = 1; i <= 3; i++) {
            for (int l = 1; l <= 3; l++) {
                if (i == 2 && l == 2) {
                    break outerLoop; // Breaks out of the outer loop
                }
                System.out.println("i=" + i + ", l=" + l);
            }
        }
        
        System.out.println("\nLabeled continue:");
        outerLoop2: for (int i = 1; i <= 3; i++) {
            for (int l = 1; l <= 3; l++) {
                if (i == 2 && l == 2) {
                    continue outerLoop2; // Skips to the next iteration of the outer loop
                }
                System.out.println("i=" + i + ", l=" + l);
            }
        }
    }
}