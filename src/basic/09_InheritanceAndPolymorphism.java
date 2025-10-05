/**
 * Inheritance and Polymorphism in Java
 * 
 * This example demonstrates key OOP concepts in Java:
 * 1. Inheritance (extends keyword)
 * 2. Method overriding
 * 3. super keyword
 * 4. Polymorphism (method overriding and method overloading)
 * 5. Abstract classes and methods
 * 6. Final keyword
 */
public class InheritanceAndPolymorphism {
    public static void main(String[] args) {
        System.out.println("Inheritance and Polymorphism in Java:");
        
        // Creating objects of derived classes
        Dog dog = new Dog("Buddy", "Golden Retriever");
        Cat cat = new Cat("Whiskers", "Orange");
        
        // Calling methods
        System.out.println("\nDog:");
        dog.displayInfo();
        dog.makeSound();
        dog.fetch();
        
        System.out.println("\nCat:");
        cat.displayInfo();
        cat.makeSound();
        cat.climb();
        
        // Polymorphism - using parent reference to refer to child objects
        System.out.println("\nPolymorphism:");
        Animal animal1 = new Dog("Rex", "German Shepherd");
        Animal animal2 = new Cat("Fluffy", "White");
        
        // Calling overridden methods - runtime polymorphism
        animal1.makeSound();  // Calls Dog's makeSound method
        animal2.makeSound();  // Calls Cat's makeSound method
        
        // Using instanceof operator
        System.out.println("\nUsing instanceof operator:");
        System.out.println("animal1 is Dog: " + (animal1 instanceof Dog));
        System.out.println("animal1 is Animal: " + (animal1 instanceof Animal));
        System.out.println("animal2 is Cat: " + (animal2 instanceof Cat));
        System.out.println("animal2 is Animal: " + (animal2 instanceof Animal));
        
        // Abstract class example
        System.out.println("\nAbstract class example:");
        // Animal abstractAnimal = new Animal("Generic"); // This would cause compilation error
        Shape circle = new Circle("Circle", 5.0);
        Shape rectangle = new Rectangle("Rectangle", 4.0, 6.0);
        
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
    }
}

// Parent class (Superclass)
class Animal {
    protected String name;  // protected - accessible in same package and subclasses
    
    public Animal(String name) {
        this.name = name;
    }
    
    // Method that can be overridden
    public void makeSound() {
        System.out.println(name + " makes a sound");
    }
    
    // Method that cannot be overridden (final)
    public final void sleep() {
        System.out.println(name + " is sleeping");
    }
    
    // Method to display basic info
    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}

// Child class (Subclass) inheriting from Animal
class Dog extends Animal {
    private String breed;
    
    public Dog(String name, String breed) {
        // Calling parent constructor using super
        super(name);
        this.breed = breed;
    }
    
    // Overriding parent method
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    // Additional method specific to Dog
    public void fetch() {
        System.out.println(name + " is fetching the ball");
    }
    
    // Overriding displayInfo method
    @Override
    public void displayInfo() {
        // Calling parent method using super
        super.displayInfo();
        System.out.println("Breed: " + breed);
    }
}

// Another child class inheriting from Animal
class Cat extends Animal {
    private String color;
    
    public Cat(String name, String color) {
        super(name);
        this.color = color;
    }
    
    // Overriding parent method
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    // Additional method specific to Cat
    public void climb() {
        System.out.println(name + " is climbing a tree");
    }
    
    // Overriding displayInfo method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Color: " + color);
    }
}

// Abstract class
abstract class Shape {
    protected String name;
    
    public Shape(String name) {
        this.name = name;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract double calculateArea();
    
    // Concrete method
    public void displayName() {
        System.out.println("Shape: " + name);
    }
}

// Concrete class extending abstract class
class Circle extends Shape {
    private double radius;
    
    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }
    
    // Implementing abstract method
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Another concrete class extending abstract class
class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }
    
    // Implementing abstract method
    @Override
    public double calculateArea() {
        return width * height;
    }
}