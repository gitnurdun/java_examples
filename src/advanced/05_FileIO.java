/**
 * File I/O Operations in Java
 * 
 * This example demonstrates file I/O operations in Java:
 * 1. File class and file operations
 * 2. Reading and writing text files
 * 3. Reading and writing binary files
 * 4. Buffered I/O streams
 * 5. Try-with-resources statement
 * 6. FileChannel and NIO (New I/O)
 * 7. Serialization and deserialization
 * 8. Path and Files classes (Java 7+)
 */
import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.file.*;
import java.util.*;

public class FileIOExample {
    public static void main(String[] args) {
        System.out.println("File I/O Operations in Java:");
        
        // File class operations
        System.out.println("\n1. File Class Operations:");
        File file = new File("example.txt");
        
        try {
            // Create new file
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
            
            // File information
            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Can read: " + file.canRead());
            System.out.println("Can write: " + file.canWrite());
            System.out.println("Is file: " + file.isFile());
            System.out.println("Is directory: " + file.isDirectory());
            
            // Create directory
            File dir = new File("test_directory");
            if (dir.mkdir()) {
                System.out.println("Directory created: " + dir.getName());
            }
            
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
        
        // Writing to text file
        System.out.println("\n2. Writing to Text File:");
        try (FileWriter writer = new FileWriter("example.txt");
             BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            
            bufferedWriter.write("Hello, World!");
            bufferedWriter.newLine();
            bufferedWriter.write("This is a sample text file.");
            bufferedWriter.newLine();
            bufferedWriter.write("Java File I/O Example");
            
            System.out.println("Text written to file successfully.");
            
        } catch (IOException e) {
            System.out.println("An error occurred while writing: " + e.getMessage());
        }
        
        // Reading from text file
        System.out.println("\n3. Reading from Text File:");
        try (FileReader reader = new FileReader("example.txt");
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            
            String line;
            System.out.println("File contents:");
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            
        } catch (IOException e) {
            System.out.println("An error occurred while reading: " + e.getMessage());
        }
        
        // Writing to binary file
        System.out.println("\n4. Writing to Binary File:");
        try (FileOutputStream fos = new FileOutputStream("binary_example.dat");
             DataOutputStream dos = new DataOutputStream(fos)) {
            
            dos.writeInt(123);
            dos.writeDouble(45.67);
            dos.writeBoolean(true);
            dos.writeUTF("Hello Binary World");
            
            System.out.println("Binary data written to file successfully.");
            
        } catch (IOException e) {
            System.out.println("An error occurred while writing binary data: " + e.getMessage());
        }
        
        // Reading from binary file
        System.out.println("\n5. Reading from Binary File:");
        try (FileInputStream fis = new FileInputStream("binary_example.dat");
             DataInputStream dis = new DataInputStream(fis)) {
            
            int intValue = dis.readInt();
            double doubleValue = dis.readDouble();
            boolean boolValue = dis.readBoolean();
            String stringValue = dis.readUTF();
            
            System.out.println("Read from binary file:");
            System.out.println("Integer: " + intValue);
            System.out.println("Double: " + doubleValue);
            System.out.println("Boolean: " + boolValue);
            System.out.println("String: " + stringValue);
            
        } catch (IOException e) {
            System.out.println("An error occurred while reading binary data: " + e.getMessage());
        }
        
        // FileChannel example (NIO)
        System.out.println("\n6. FileChannel Example (NIO):");
        try (RandomAccessFile raf = new RandomAccessFile("nio_example.txt", "rw");
             FileChannel channel = raf.getChannel()) {
            
            // Writing data using FileChannel
            String data = "Hello NIO World!";
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            buffer.clear();
            buffer.put(data.getBytes());
            buffer.flip();
            
            while (buffer.hasRemaining()) {
                channel.write(buffer);
            }
            
            System.out.println("Data written using FileChannel.");
            
            // Reading data using FileChannel
            channel.position(0);  // Reset position to beginning
            buffer.clear();
            int bytesRead = channel.read(buffer);
            
            if (bytesRead > 0) {
                buffer.flip();
                byte[] bytes = new byte[bytesRead];
                buffer.get(bytes);
                System.out.println("Data read using FileChannel: " + new String(bytes));
            }
            
        } catch (IOException e) {
            System.out.println("An error occurred with FileChannel: " + e.getMessage());
        }
        
        // Path and Files class example (Java 7+)
        System.out.println("\n7. Path and Files Class Example:");
        Path path = Paths.get("path_example.txt");
        
        try {
            // Writing using Files class
            List<String> lines = Arrays.asList(
                "Line 1: Hello from Path and Files",
                "Line 2: This is line 2",
                "Line 3: This is line 3"
            );
            Files.write(path, lines, StandardCharsets.UTF_8);
            System.out.println("Data written using Files.write()");
            
            // Reading using Files class
            List<String> readLines = Files.readAllLines(path, StandardCharsets.UTF_8);
            System.out.println("Data read using Files.readAllLines():");
            for (String line : readLines) {
                System.out.println(line);
            }
            
            // Check if file exists
            System.out.println("File exists: " + Files.exists(path));
            
            // Get file attributes
            System.out.println("File size: " + Files.size(path) + " bytes");
            
        } catch (IOException e) {
            System.out.println("An error occurred with Path and Files: " + e.getMessage());
        }
        
        // Serialization example
        System.out.println("\n8. Serialization Example:");
        Person person = new Person("Alice", 25, "alice@example.com");
        
        // Serialize object
        try (FileOutputStream fos = new FileOutputStream("person.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(person);
            System.out.println("Person object serialized successfully.");
            
        } catch (IOException e) {
            System.out.println("An error occurred during serialization: " + e.getMessage());
        }
        
        // Deserialize object
        try (FileInputStream fis = new FileInputStream("person.ser");
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            Person deserializedPerson = (Person) ois.readObject();
            System.out.println("Person object deserialized successfully.");
            System.out.println("Deserialized person: " + deserializedPerson);
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("An error occurred during deserialization: " + e.getMessage());
        }
        
        // Cleanup - delete created files
        System.out.println("\n9. Cleanup:");
        deleteFile("example.txt");
        deleteFile("binary_example.dat");
        deleteFile("nio_example.txt");
        deleteFile("path_example.txt");
        deleteFile("person.ser");
        deleteFile("test_directory");
    }
    
    // Utility method to delete files/directories
    public static void deleteFile(String filename) {
        File file = new File(filename);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Deleted: " + filename);
            } else {
                System.out.println("Failed to delete: " + filename);
            }
        }
    }
}

// Serializable class for serialization example
class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    private String email;
    
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", email='" + email + "'}";
    }
}