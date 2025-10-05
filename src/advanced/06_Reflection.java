/**
 * Reflection in Java
 * 
 * This example demonstrates reflection in Java:
 * 1. Class introspection
 * 2. Accessing fields, methods, and constructors
 * 3. Creating objects dynamically
 * 4. Invoking methods dynamically
 * 5. Accessing private members
 * 6. Annotations and reflection
 */
import java.lang.reflect.*;

public class ReflectionExample {
    public static void main(String[] args) {
        System.out.println("Reflection in Java:");
        
        try {
            // Getting Class object
            System.out.println("\n1. Getting Class Object:");
            Class<?> clazz = Class.forName("Person");
            System.out.println("Class name: " + clazz.getName());
            System.out.println("Simple name: " + clazz.getSimpleName());
            System.out.println("Package: " + clazz.getPackage().getName());
            
            // Creating object using reflection
            System.out.println("\n2. Creating Objects Using Reflection:");
            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
            Object person = constructor.newInstance("Alice", 25);
            System.out.println("Created object: " + person);
            
            // Accessing fields
            System.out.println("\n3. Accessing Fields:");
            Field[] fields = clazz.getDeclaredFields();
            System.out.println("Fields:");
            for (Field field : fields) {
                System.out.println("  " + field.getName() + " : " + field.getType());
            }
            
            // Accessing methods
            System.out.println("\n4. Accessing Methods:");
            Method[] methods = clazz.getDeclaredMethods();
            System.out.println("Methods:");
            for (Method method : methods) {
                System.out.println("  " + method.getName() + " : " + method.getReturnType());
            }
            
            // Invoking methods using reflection
            System.out.println("\n5. Invoking Methods Using Reflection:");
            Method getNameMethod = clazz.getMethod("getName");
            String name = (String) getNameMethod.invoke(person);
            System.out.println("Name: " + name);
            
            Method setNameMethod = clazz.getMethod("setName", String.class);
            setNameMethod.invoke(person, "Bob");
            System.out.println("After setting name to Bob: " + getNameMethod.invoke(person));
            
            // Accessing private fields
            System.out.println("\n6. Accessing Private Fields:");
            Field privateField = clazz.getDeclaredField("id");
            privateField.setAccessible(true);  // Bypass private access modifier
            int id = (int) privateField.get(person);
            System.out.println("Private field 'id': " + id);
            
            privateField.set(person, 999);
            System.out.println("After setting private field 'id' to 999: " + privateField.get(person));
            
            // Getting annotations
            System.out.println("\n7. Getting Annotations:");
            if (clazz.isAnnotationPresent(Developer.class)) {
                Developer dev = clazz.getAnnotation(Developer.class);
                System.out.println("Class Developer: " + dev.name() + ", Version: " + dev.version());
            }
            
            Method introMethod = clazz.getMethod("introduce");
            if (introMethod.isAnnotationPresent(Deprecated.class)) {
                System.out.println("Method 'introduce' is deprecated");
            }
            
            // Getting parameter types
            System.out.println("\n8. Method Parameter Types:");
            Method setAgeMethod = clazz.getMethod("setAge", int.class);
            Class<?>[] paramTypes = setAgeMethod.getParameterTypes();
            System.out.println("setAge method parameters:");
            for (Class<?> paramType : paramTypes) {
                System.out.println("  " + paramType.getName());
            }
            
        } catch (ClassNotFoundException | NoSuchMethodException | InstantiationException | 
                 IllegalAccessException | InvocationTargetException | NoSuchFieldException e) {
            System.out.println("Reflection error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

// Class for reflection example
@Developer(name = "John Doe", version = "1.0")
class Person {
    private int id = 123;
    public String name;
    public int age;
    
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    @Deprecated
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

// Custom annotation for reflection example
@interface Developer {
    String name();
    String version();
}