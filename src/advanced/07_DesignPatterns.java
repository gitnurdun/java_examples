/**
 * Design Patterns in Java
 * 
 * This example demonstrates common design patterns in Java:
 * 1. Singleton Pattern
 * 2. Factory Pattern
 * 3. Observer Pattern
 * 4. Strategy Pattern
 * 5. Decorator Pattern
 * 6. Builder Pattern
 */
import java.util.*;

// 1. Singleton Pattern
class Singleton {
    private static Singleton instance;
    
    private Singleton() {
        // Private constructor prevents instantiation
    }
    
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

// 2. Factory Pattern
// Product interface
interface Shape {
    void draw();
}

// Concrete products
class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }
}

// Factory class
class ShapeFactory {
    public Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        
        return null;
    }
}

// 3. Observer Pattern
// Observer interface
interface Observer {
    void update(String message);
}

// Subject interface
interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String message);
}

// Concrete subject
class NewsAgency implements Subject {
    private List<Observer> observers;
    private String news;
    
    public NewsAgency() {
        observers = new ArrayList<>();
    }
    
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    public void setNews(String news) {
        this.news = news;
        notifyObservers(news);
    }
}

// Concrete observer
class NewsChannel implements Observer {
    private String name;
    
    public NewsChannel(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String message) {
        System.out.println(name + " received news: " + message);
    }
}

// 4. Strategy Pattern
// Strategy interface
interface PaymentStrategy {
    void pay(int amount);
}

// Concrete strategies
class CreditCardStrategy implements PaymentStrategy {
    private String name;
    private String cardNumber;
    
    public CreditCardStrategy(String name, String cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }
    
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class PayPalStrategy implements PaymentStrategy {
    private String email;
    
    public PayPalStrategy(String email) {
        this.email = email;
    }
    
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}

// Context class
class ShoppingCart {
    private List<Integer> items;
    private PaymentStrategy paymentStrategy;
    
    public ShoppingCart() {
        items = new ArrayList<>();
    }
    
    public void addItem(int price) {
        items.add(price);
    }
    
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    
    public int calculateTotal() {
        return items.stream().mapToInt(Integer::intValue).sum();
    }
    
    public void pay() {
        int amount = calculateTotal();
        paymentStrategy.pay(amount);
    }
}

// 5. Decorator Pattern
// Component interface
interface Coffee {
    int getCost();
    String getDescription();
}

// Concrete component
class SimpleCoffee implements Coffee {
    @Override
    public int getCost() {
        return 5;
    }
    
    @Override
    public String getDescription() {
        return "Simple coffee";
    }
}

// Decorator abstract class
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete decorators
class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public int getCost() {
        return coffee.getCost() + 2;
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Milk";
    }
}

class Sugar extends CoffeeDecorator {
    public Sugar(Coffee coffee) {
        super(coffee);
    }
    
    @Override
    public int getCost() {
        return coffee.getCost() + 1;
    }
    
    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }
}

// 6. Builder Pattern
class PersonBuilder {
    private String name;
    private int age;
    private String address;
    private String email;
    
    public PersonBuilder setName(String name) {
        this.name = name;
        return this;
    }
    
    public PersonBuilder setAge(int age) {
        this.age = age;
        return this;
    }
    
    public PersonBuilder setAddress(String address) {
        this.address = address;
        return this;
    }
    
    public PersonBuilder setEmail(String email) {
        this.email = email;
        return this;
    }
    
    public Person build() {
        return new Person(name, age, address, email);
    }
}

class Person {
    private String name;
    private int age;
    private String address;
    private String email;
    
    public Person(String name, int age, String address, String email) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + 
               ", address='" + address + "', email='" + email + "'}";
    }
}

public class DesignPatterns {
    public static void main(String[] args) {
        System.out.println("Design Patterns in Java:");
        
        // 1. Singleton Pattern
        System.out.println("\n1. Singleton Pattern:");
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        System.out.println("Are both instances same? " + (singleton1 == singleton2));
        singleton1.showMessage();
        
        // 2. Factory Pattern
        System.out.println("\n2. Factory Pattern:");
        ShapeFactory shapeFactory = new ShapeFactory();
        
        Shape shape1 = shapeFactory.getShape("CIRCLE");
        shape1.draw();
        
        Shape shape2 = shapeFactory.getShape("RECTANGLE");
        shape2.draw();
        
        Shape shape3 = shapeFactory.getShape("SQUARE");
        shape3.draw();
        
        // 3. Observer Pattern
        System.out.println("\n3. Observer Pattern:");
        NewsAgency newsAgency = new NewsAgency();
        
        NewsChannel channel1 = new NewsChannel("Channel 1");
        NewsChannel channel2 = new NewsChannel("Channel 2");
        
        newsAgency.addObserver(channel1);
        newsAgency.addObserver(channel2);
        
        newsAgency.setNews("Breaking News: Java 17 Released!");
        
        // 4. Strategy Pattern
        System.out.println("\n4. Strategy Pattern:");
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(100);
        cart.addItem(50);
        
        // Pay with credit card
        cart.setPaymentStrategy(new CreditCardStrategy("John Doe", "1234"));
        cart.pay();
        
        // Pay with PayPal
        cart.setPaymentStrategy(new PayPalStrategy("john@example.com"));
        cart.pay();
        
        // 5. Decorator Pattern
        System.out.println("\n5. Decorator Pattern:");
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " - Cost: " + coffee.getCost());
        
        coffee = new Milk(coffee);
        System.out.println(coffee.getDescription() + " - Cost: " + coffee.getCost());
        
        coffee = new Sugar(coffee);
        System.out.println(coffee.getDescription() + " - Cost: " + coffee.getCost());
        
        // 6. Builder Pattern
        System.out.println("\n6. Builder Pattern:");
        Person person = new PersonBuilder()
                        .setName("Alice")
                        .setAge(30)
                        .setAddress("123 Main St")
                        .setEmail("alice@example.com")
                        .build();
        
        System.out.println(person);
    }
}