/**
 * Classes and Objects in Java
 * 
 * This example demonstrates the fundamentals of Object-Oriented Programming in Java:
 * 1. Class definition
 * 2. Object creation and instantiation
 * 3. Instance variables and methods
 * 4. Static variables and methods
 * 5. Constructors
 * 6. 'this' keyword
 * 7. Access modifiers (public, private, protected, default)
 */
public class ClassesAndObjects {
    // Main method - entry point of the program
    public static void main(String[] args) {
        System.out.println("Classes and Objects in Java:");
        
        // Creating objects (instances) of the Person class
        Person person1 = new Person("Alice", 25);
        Person person2 = new Person("Bob", 30);
        
        // Accessing object properties and methods
        System.out.println("\nPerson 1:");
        System.out.println("Name: " + person1.getName());
        System.out.println("Age: " + person1.getAge());
        person1.introduce();
        
        System.out.println("\nPerson 2:");
        System.out.println("Name: " + person2.getName());
        System.out.println("Age: " + person2.getAge());
        person2.introduce();
        
        // Modifying object properties
        person1.setAge(26);
        System.out.println("\nAfter updating Alice's age:");
        person1.introduce();
        
        // Using static variables and methods
        System.out.println("\nStatic Variables and Methods:");
        System.out.println("Person count: " + Person.getPersonCount());
        Person.displaySpecies();
        
        // Creating object using default constructor
        Person person3 = new Person();
        person3.setName("Charlie");
        person3.setAge(35);
        System.out.println("\nPerson 3 (created with default constructor):");
        person3.introduce();
    }
}

// Person class definition
class Person {
    // Instance variables (properties)
    private String name;  // private access - only accessible within this class
    private int age;      // private access - only accessible within this class
    
    // Static variable (shared by all instances)
    private static int personCount = 0;
    private static final String species = "Homo sapiens";
    
    // Default constructor
    public Person() {
        // 'this' refers to the current object
        this.name = "Unknown";
        this.age = 0;
        personCount++; // Increment the static counter
    }
    
    // Parameterized constructor
    public Person(String name, int age) {
        // 'this.name' refers to the instance variable
        // 'name' refers to the parameter
        this.name = name;
        this.age = age;
        personCount++; // Increment the static counter
    }
    
    // Getter methods (accessors)
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // Setter methods (mutators)
    public void setName(String name) {
        // 'this.name' refers to the instance variable
        // 'name' refers to the parameter
        this.name = name;
    }
    
    public void setAge(int age) {
        if (age >= 0) {  // Basic validation
            this.age = age;
        }
    }
    
    // Instance methods
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
    }
    
    // Static methods (belong to the class, not to any specific instance)
    public static int getPersonCount() {
        return personCount;
    }
    
    public static void displaySpecies() {
        System.out.println("All persons are of species: " + species);
    }
}