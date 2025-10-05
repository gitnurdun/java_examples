/**
 * Interfaces in Java
 * 
 * This example demonstrates interfaces in Java:
 * 1. Interface definition and implementation
 * 2. Multiple interface implementation
 * 3. Default methods in interfaces (Java 8+)
 * 4. Static methods in interfaces (Java 8+)
 * 5. Private methods in interfaces (Java 9+)
 * 6. Marker interfaces
 * 7. Functional interfaces (Java 8+)
 */
public class InterfacesExample {
    public static void main(String[] args) {
        System.out.println("Interfaces in Java:");
        
        // Creating objects that implement interfaces
        Flyable bird = new Bird("Sparrow");
        Flyable airplane = new Airplane("Boeing 747");
        Swimmable fish = new Fish("Goldfish");
        Swimmable duck = new Duck("Donald");
        
        // Calling interface methods
        System.out.println("\nFlyable objects:");
        bird.fly();
        airplane.fly();
        
        System.out.println("\nSwimmable objects:");
        fish.swim();
        duck.swim();
        
        // Objects implementing multiple interfaces
        System.out.println("\nDuck implementing multiple interfaces:");
        if (duck instanceof Flyable) {
            ((Flyable) duck).fly();
        }
        duck.swim();
        
        // Using default methods
        System.out.println("\nUsing default methods:");
        bird.land();  // Default method from Flyable interface
        airplane.land();
        
        // Using static methods
        System.out.println("\nUsing static methods:");
        Flyable.checkWeather();  // Static method from Flyable interface
        
        // Functional interface with lambda expression
        System.out.println("\nFunctional interface with lambda:");
        Drawable drawable = () -> System.out.println("Drawing something...");
        drawable.draw();
        
        // Functional interface with method reference
        System.out.println("\nFunctional interface with method reference:");
        Calculator adder = (a, b) -> a + b;
        Calculator multiplier = (a, b) -> a * b;
        
        System.out.println("5 + 3 = " + adder.calculate(5, 3));
        System.out.println("5 * 3 = " + multiplier.calculate(5, 3));
    }
}

// Basic interface
interface Flyable {
    // Abstract method (implicitly public and abstract)
    void fly();
    
    // Default method (Java 8+) - provides default implementation
    default void land() {
        System.out.println("Landing safely...");
    }
    
    // Static method (Java 8+) - belongs to interface, not implementation
    static void checkWeather() {
        System.out.println("Checking weather conditions for flight...");
    }
    
    // Private method (Java 9+) - helper method for default methods
    private void prepareForFlight() {
        System.out.println("Preparing for flight...");
    }
    
    // Private static method (Java 9+)
    private static void checkFlightConditions() {
        System.out.println("Checking flight conditions...");
    }
}

// Another interface
interface Swimmable {
    void swim();
    
    default void dive() {
        System.out.println("Diving underwater...");
    }
}

// Class implementing single interface
class Bird implements Flyable {
    private String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    @Override
    public void fly() {
        System.out.println(name + " is flying with wings");
    }
}

// Class implementing single interface
class Airplane implements Flyable {
    private String model;
    
    public Airplane(String model) {
        this.model = model;
    }
    
    @Override
    public void fly() {
        System.out.println(model + " is flying with engines");
    }
}

// Class implementing single interface
class Fish implements Swimmable {
    private String type;
    
    public Fish(String type) {
        this.type = type;
    }
    
    @Override
    public void swim() {
        System.out.println(type + " is swimming with fins");
    }
}

// Class implementing multiple interfaces
class Duck implements Flyable, Swimmable {
    private String name;
    
    public Duck(String name) {
        this.name = name;
    }
    
    @Override
    public void fly() {
        System.out.println(name + " is flying with wings (but not very well)");
    }
    
    @Override
    public void swim() {
        System.out.println(name + " is swimming with webbed feet");
    }
    
    // Can override default methods if needed
    @Override
    public void land() {
        System.out.println(name + " is landing clumsily");
    }
}

// Functional interface - interface with single abstract method
@FunctionalInterface
interface Drawable {
    void draw();
}

// Another functional interface with parameters
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

// Marker interface - interface with no methods
interface Serializable {
    // No methods - used to mark classes as serializable
}