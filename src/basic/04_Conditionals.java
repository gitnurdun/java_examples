/**
 * Control Structures - Conditionals in Java
 * 
 * This example demonstrates conditional statements in Java:
 * 1. if statement
 * 2. if-else statement
 * 3. if-else if-else statement
 * 4. Nested if statements
 * 5. switch statement
 */
public class Conditionals {
    public static void main(String[] args) {
        // Simple if statement
        int number = 10;
        System.out.println("Simple if statement:");
        if (number > 0) {
            System.out.println(number + " is positive");
        }
        
        // if-else statement
        int num = -5;
        System.out.println("\nif-else statement:");
        if (num > 0) {
            System.out.println(num + " is positive");
        } else {
            System.out.println(num + " is negative or zero");
        }
        
        // if-else if-else statement
        int score = 85;
        System.out.println("\nif-else if-else statement:");
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // Nested if statements
        int age = 25;
        boolean hasLicense = true;
        System.out.println("\nNested if statements:");
        if (age >= 18) {
            if (hasLicense) {
                System.out.println("Can drive legally");
            } else {
                System.out.println("Adult but no license");
            }
        } else {
            System.out.println("Not old enough to drive");
        }
        
        // Switch statement
        int day = 3;
        System.out.println("\nSwitch statement:");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }
        
        // Switch statement with string
        String fruit = "apple";
        System.out.println("\nSwitch statement with strings:");
        switch (fruit) {
            case "apple":
                System.out.println("It's an apple");
                break;
            case "banana":
                System.out.println("It's a banana");
                break;
            case "orange":
                System.out.println("It's an orange");
                break;
            default:
                System.out.println("Unknown fruit");
                break;
        }
        
        // Switch expression (Java 14+)
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        System.out.println("\nSwitch expression: " + dayType);
    }
}