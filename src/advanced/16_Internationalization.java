/**
 * Internationalization and Localization in Java
 * 
 * This example demonstrates internationalization and localization concepts:
 * 1. Resource bundles
 * 2. Locale handling
 * 3. Message formatting
 * 4. Date, number, and currency formatting
 * 5. Java modules (Java 9+)
 * 6. Text encoding and Unicode
 */
import java.util.*;
import java.util.stream.*;
import java.text.*;
import java.time.*;
import java.time.format.*;
import java.nio.charset.*;
import java.io.*;

// Resource bundle example - English
class Messages_en extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][] {
            {"greeting", "Hello"},
            {"farewell", "Goodbye"},
            {"question", "How are you?"},
            {"message", "Today is {0} and the time is {1}"},
            {"price", "Price: {0}"},
            {"items", "You have {0} items in your cart"}
        };
    }
}

// Resource bundle example - Spanish
class Messages_es extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][] {
            {"greeting", "Hola"},
            {"farewell", "Adiós"},
            {"question", "¿Cómo estás?"},
            {"message", "Hoy es {0} y la hora es {1}"},
            {"price", "Precio: {0}"},
            {"items", "Tienes {0} artículos en tu carrito"}
        };
    }
}

// Resource bundle example - French
class Messages_fr extends ListResourceBundle {
    @Override
    protected Object[][] getContents() {
        return new Object[][] {
            {"greeting", "Bonjour"},
            {"farewell", "Au revoir"},
            {"question", "Comment allez-vous?"},
            {"message", "Aujourd'hui est {0} et l'heure est {1}"},
            {"price", "Prix: {0}"},
            {"items", "Vous avez {0} articles dans votre panier"}
        };
    }
}

// Module example (Java 9+) - This would be in module-info.java in a real project
/*
module com.example.mymodule {
    requires java.base;
    requires java.logging;
    requires java.desktop;
    
    exports com.example.mymodule.api;
    exports com.example.mymodule.util;
    
    opens com.example.mymodule.impl to java.base;
    
    uses com.example.mymodule.spi.Service;
    provides com.example.mymodule.spi.Service with com.example.mymodule.impl.ServiceImpl;
}
*/

public class Internationalization {
    public static void main(String[] args) {
        System.out.println("Internationalization and Localization in Java:");
        
        // Resource bundles
        System.out.println("\n1. Resource Bundles:");
        demonstrateResourceBundles();
        
        // Locale handling
        System.out.println("\n2. Locale Handling:");
        demonstrateLocaleHandling();
        
        // Message formatting
        System.out.println("\n3. Message Formatting:");
        demonstrateMessageFormatting();
        
        // Date and number formatting
        System.out.println("\n4. Date and Number Formatting:");
        demonstrateFormatting();
        
        // Unicode and text encoding
        System.out.println("\n5. Unicode and Text Encoding:");
        demonstrateUnicodeAndEncoding();
        
        // Java modules concepts
        System.out.println("\n6. Java Modules (Concepts):");
        demonstrateModules();
    }
    
    public static void demonstrateResourceBundles() {
        System.out.println("Resource bundle examples:");
        
        // Available locales
        Locale[] availableLocales = Locale.getAvailableLocales();
        System.out.println("Available locales: " + availableLocales.length);
        
        // Test different locales
        Locale[] testLocales = {
            Locale.ENGLISH,
            new Locale("es"),
            Locale.FRENCH,
            Locale.GERMAN,
            Locale.JAPANESE
        };
        
        for (Locale locale : testLocales) {
            try {
                ResourceBundle bundle = ResourceBundle.getBundle("Messages", locale);
                System.out.println("\nLocale: " + locale);
                System.out.println("  Greeting: " + bundle.getString("greeting"));
                System.out.println("  Farewell: " + bundle.getString("farewell"));
                System.out.println("  Question: " + bundle.getString("question"));
            } catch (MissingResourceException e) {
                System.out.println("  No resource bundle found for: " + locale);
            }
        }
    }
    
    public static void demonstrateLocaleHandling() {
        System.out.println("Locale handling:");
        
        // Default locale
        Locale defaultLocale = Locale.getDefault();
        System.out.println("Default locale: " + defaultLocale);
        
        // Create custom locale
        Locale customLocale = new Locale("en", "US");
        System.out.println("Custom locale: " + customLocale);
        
        // Locale components
        System.out.println("Language: " + customLocale.getLanguage());
        System.out.println("Country: " + customLocale.getCountry());
        System.out.println("Display name: " + customLocale.getDisplayName());
        System.out.println("Display language: " + customLocale.getDisplayLanguage());
        System.out.println("Display country: " + customLocale.getDisplayCountry());
        
        // Available locales for specific functionality
        Locale[] dateLocales = DateFormat.getAvailableLocales();
        System.out.println("Date format locales: " + dateLocales.length);
        
        Locale[] numberLocales = NumberFormat.getAvailableLocales();
        System.out.println("Number format locales: " + numberLocales.length);
    }
    
    public static void demonstrateMessageFormatting() {
        System.out.println("Message formatting:");
        
        Locale locale = Locale.ENGLISH;
        ResourceBundle bundle = ResourceBundle.getBundle("Messages", locale);
        
        // Simple message
        String greeting = bundle.getString("greeting");
        System.out.println("Simple message: " + greeting);
        
        // Parameterized message
        String pattern = bundle.getString("message");
        MessageFormat formatter = new MessageFormat(pattern, locale);
        
        Date today = new Date();
        String time = "10:30 AM";
        String formattedMessage = formatter.format(new Object[]{today, time});
        System.out.println("Formatted message: " + formattedMessage);
        
        // Number formatting in messages
        String pricePattern = bundle.getString("price");
        MessageFormat priceFormatter = new MessageFormat(pricePattern, locale);
        double price = 29.99;
        String formattedPrice = priceFormatter.format(new Object[]{price});
        System.out.println("Formatted price: " + formattedPrice);
        
        // Plural formatting
        String itemsPattern = bundle.getString("items");
        MessageFormat itemsFormatter = new MessageFormat(itemsPattern, locale);
        int itemCount = 5;
        String formattedItems = itemsFormatter.format(new Object[]{itemCount});
        System.out.println("Formatted items: " + formattedItems);
    }
    
    public static void demonstrateFormatting() {
        System.out.println("Date and number formatting:");
        
        Date now = new Date();
        double amount = 1234.567;
        int number = 1234567;
        
        // Different locales
        Locale[] locales = {Locale.US, Locale.UK, Locale.GERMANY, Locale.FRANCE};
        
        for (Locale locale : locales) {
            System.out.println("\nLocale: " + locale);
            
            // Date formatting
            DateFormat dateFormat = DateFormat.getDateInstance(DateFormat.LONG, locale);
            System.out.println("  Date: " + dateFormat.format(now));
            
            // Time formatting
            DateFormat timeFormat = DateFormat.getTimeInstance(DateFormat.MEDIUM, locale);
            System.out.println("  Time: " + timeFormat.format(now));
            
            // Number formatting
            NumberFormat numberFormat = NumberFormat.getNumberInstance(locale);
            System.out.println("  Number: " + numberFormat.format(number));
            
            // Currency formatting
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);
            System.out.println("  Currency: " + currencyFormat.format(amount));
            
            // Percentage formatting
            NumberFormat percentFormat = NumberFormat.getPercentInstance(locale);
            System.out.println("  Percentage: " + percentFormat.format(0.1234));
        }
        
        // Modern date/time formatting (Java 8+)
        System.out.println("\nModern Date/Time Formatting:");
        LocalDateTime dateTime = LocalDateTime.now();
        
        // Predefined formats
        System.out.println("ISO_LOCAL_DATE_TIME: " + 
                          dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        // Custom formats
        DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm:ss");
        System.out.println("Custom format: " + dateTime.format(customFormatter));
        
        // Localized formats
        DateTimeFormatter localizedFormatter = 
            DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy", Locale.ENGLISH);
        System.out.println("Localized format: " + dateTime.format(localizedFormatter));
    }
    
    public static void demonstrateUnicodeAndEncoding() {
        System.out.println("Unicode and text encoding:");
        
        // Unicode characters
        String unicodeText = "Hello 世界 🌍 Привет 🎉";
        System.out.println("Unicode text: " + unicodeText);
        
        // Character encoding
        try {
            String text = "Hello, World! 你好世界";
            
            // UTF-8 encoding
            byte[] utf8Bytes = text.getBytes(StandardCharsets.UTF_8);
            System.out.println("UTF-8 bytes: " + Arrays.toString(utf8Bytes));
            String utf8Decoded = new String(utf8Bytes, StandardCharsets.UTF_8);
            System.out.println("UTF-8 decoded: " + utf8Decoded);
            
            // UTF-16 encoding
            byte[] utf16Bytes = text.getBytes(StandardCharsets.UTF_16);
            System.out.println("UTF-16 bytes length: " + utf16Bytes.length);
            String utf16Decoded = new String(utf16Bytes, StandardCharsets.UTF_16);
            System.out.println("UTF-16 decoded: " + utf16Decoded);
            
        } catch (Exception e) {
            System.out.println("Encoding error: " + e.getMessage());
        }
        
        // Character properties
        String sample = "A1🌍";
        System.out.println("\nCharacter analysis:");
        for (int i = 0; i < sample.length(); i++) {
            char ch = sample.charAt(i);
            System.out.println("  Character '" + ch + "': " +
                             "Unicode: " + String.format("U+%04X", (int)ch) +
                             ", Type: " + Character.getType(ch));
        }
    }
    
    public static void demonstrateModules() {
        System.out.println("Java Modules (Java 9+) Concepts:");
        
        System.out.println("1. Module Declaration:");
        System.out.println("   module my.module {");
        System.out.println("       requires java.base;");
        System.out.println("       requires transitive java.logging;");
        System.out.println("       exports com.example.api;");
        System.out.println("       opens com.example.impl;");
        System.out.println("       uses com.example.spi.Service;");
        System.out.println("       provides com.example.spi.Service with com.example.impl.ServiceImpl;");
        System.out.println("   }");
        
        System.out.println("\n2. Module Benefits:");
        System.out.println("   - Strong encapsulation");
        System.out.println("   - Reliable configuration");
        System.out.println("   - Scalable development");
        System.out.println("   - Improved performance");
        
        System.out.println("\n3. Module Commands:");
        System.out.println("   - jmod create: Create JMOD files");
        System.out.println("   - jlink: Create custom runtime images");
        System.out.println("   - java --module-path: Run modular applications");
        System.out.println("   - jdeps: Analyze dependencies");
        
        System.out.println("\n4. Migration to Modules:");
        System.out.println("   - Automatic modules for JAR files");
        System.out.println("   - Unnamed modules for classpath");
        System.out.println("   - Module path vs classpath");
        
        // Show current module information
        Module currentModule = Internationalization.class.getModule();
        System.out.println("\nCurrent module: " + currentModule.getName());
        System.out.println("Is named module: " + currentModule.isNamed());
        
        // List required modules
        Set<Module> modules = ModuleLayer.boot().modules();
        System.out.println("Boot modules count: " + modules.size());
        
        // Show some core modules
        modules.stream()
               .map(Module::getName)
               .filter(name -> name.startsWith("java."))
               .limit(10)
               .forEach(name -> System.out.println("  " + name));
    }
}