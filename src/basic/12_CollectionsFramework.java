/**
 * Collections Framework in Java
 * 
 * This example demonstrates the Java Collections Framework:
 * 1. List interface and implementations (ArrayList, LinkedList)
 * 2. Set interface and implementations (HashSet, LinkedHashSet, TreeSet)
 * 3. Map interface and implementations (HashMap, LinkedHashMap, TreeMap)
 * 4. Queue interface and implementations (PriorityQueue)
 * 5. Iterator and enhanced for loop
 * 6. Collections utility class
 * 7. Comparable and Comparator interfaces
 */
import java.util.*;

public class CollectionsFramework {
    public static void main(String[] args) {
        System.out.println("Java Collections Framework:");
        
        // List examples
        System.out.println("\n1. List Examples:");
        listExamples();
        
        // Set examples
        System.out.println("\n2. Set Examples:");
        setExamples();
        
        // Map examples
        System.out.println("\n3. Map Examples:");
        mapExamples();
        
        // Queue examples
        System.out.println("\n4. Queue Examples:");
        queueExamples();
        
        // Sorting with Comparable and Comparator
        System.out.println("\n5. Sorting Examples:");
        sortingExamples();
    }
    
    public static void listExamples() {
        // ArrayList - dynamic array implementation
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
        arrayList.add("Apple");  // Duplicates allowed
        
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Element at index 1: " + arrayList.get(1));
        System.out.println("Size: " + arrayList.size());
        
        // LinkedList - doubly linked list implementation
        List<String> linkedList = new LinkedList<>();
        linkedList.add("Dog");
        linkedList.add("Cat");
        linkedList.add("Bird");
        
        System.out.println("LinkedList: " + linkedList);
        
        // Adding at specific position
        linkedList.add(1, "Fish");
        System.out.println("After adding Fish at index 1: " + linkedList);
        
        // Removing elements
        arrayList.remove("Apple");  // Removes first occurrence
        System.out.println("ArrayList after removing Apple: " + arrayList);
        
        // Iterating through list
        System.out.println("Iterating through ArrayList:");
        for (String item : arrayList) {
            System.out.println("  " + item);
        }
    }
    
    public static void setExamples() {
        // HashSet - no duplicates, no order guarantee
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Red");
        hashSet.add("Green");
        hashSet.add("Blue");
        hashSet.add("Red");  // Duplicate, won't be added
        
        System.out.println("HashSet: " + hashSet);
        
        // LinkedHashSet - no duplicates, maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("One");
        linkedHashSet.add("Two");
        linkedHashSet.add("Three");
        linkedHashSet.add("One");  // Duplicate
        
        System.out.println("LinkedHashSet: " + linkedHashSet);
        
        // TreeSet - no duplicates, sorted order
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(8);
        treeSet.add(1);
        
        System.out.println("TreeSet: " + treeSet);
    }
    
    public static void mapExamples() {
        // HashMap - key-value pairs, no order guarantee
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Apple", 5);
        hashMap.put("Banana", 3);
        hashMap.put("Cherry", 8);
        hashMap.put("Apple", 10);  // Updates value for existing key
        
        System.out.println("HashMap: " + hashMap);
        System.out.println("Value for key 'Banana': " + hashMap.get("Banana"));
        System.out.println("Contains key 'Cherry': " + hashMap.containsKey("Cherry"));
        System.out.println("Contains value 8: " + hashMap.containsValue(8));
        
        // Iterating through map entries
        System.out.println("Iterating through HashMap:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }
        
        // LinkedHashMap - maintains insertion order
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("First", 1);
        linkedHashMap.put("Second", 2);
        linkedHashMap.put("Third", 3);
        
        System.out.println("LinkedHashMap: " + linkedHashMap);
        
        // TreeMap - sorted by keys
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Charlie", 25);
        treeMap.put("Alice", 30);
        treeMap.put("Bob", 20);
        
        System.out.println("TreeMap: " + treeMap);
    }
    
    public static void queueExamples() {
        // PriorityQueue - elements processed in priority order
        Queue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(10);
        priorityQueue.add(5);
        priorityQueue.add(20);
        priorityQueue.add(1);
        
        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("Head element (peek): " + priorityQueue.peek());
        System.out.println("Removing head element: " + priorityQueue.poll());
        System.out.println("Queue after poll: " + priorityQueue);
    }
    
    public static void sortingExamples() {
        // List of Person objects
        List<Person> people = new ArrayList<>();
        people.add(new Person("Charlie", 25));
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 20));
        people.add(new Person("Diana", 35));
        
        System.out.println("Original list: " + people);
        
        // Sorting using Comparable (natural ordering by name)
        Collections.sort(people);
        System.out.println("Sorted by name (Comparable): " + people);
        
        // Sorting using Comparator (by age)
        Collections.sort(people, new AgeComparator());
        System.out.println("Sorted by age (Comparator): " + people);
        
        // Using lambda expression for Comparator
        Collections.sort(people, (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));
        System.out.println("Sorted by age (Lambda): " + people);
        
        // Using method references
        people.sort(Comparator.comparing(Person::getName));
        System.out.println("Sorted by name (Method Reference): " + people);
    }
}

// Person class implementing Comparable
class Person implements Comparable<Person> {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // Natural ordering by name
    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
    }
    
    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}

// Comparator for sorting by age
class AgeComparator implements Comparator<Person> {
    @Override
    public int compare(Person p1, Person p2) {
        return Integer.compare(p1.getAge(), p2.getAge());
    }
}