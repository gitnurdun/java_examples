/**
 * Regular Expressions in Java
 * 
 * This example demonstrates regular expressions in Java:
 * 1. Pattern and Matcher classes
 * 2. Common regex patterns
 * 3. Pattern flags
 * 4. Capturing groups
 * 5. String methods with regex
 * 6. Validation examples
 */
import java.util.regex.*;

public class RegexExample {
    public static void main(String[] args) {
        System.out.println("Regular Expressions in Java:");
        
        // Basic pattern matching
        System.out.println("\n1. Basic Pattern Matching:");
        String text = "The quick brown fox jumps over the lazy dog";
        String pattern = "fox";
        
        if (text.contains(pattern)) {
            System.out.println("Found '" + pattern + "' in text");
        }
        
        // Using Pattern and Matcher classes
        System.out.println("\n2. Pattern and Matcher Classes:");
        Pattern p = Pattern.compile("fox");
        Matcher m = p.matcher(text);
        
        if (m.find()) {
            System.out.println("Found '" + pattern + "' at index " + m.start());
        }
        
        // Finding all matches
        System.out.println("\n3. Finding All Matches:");
        Pattern digitPattern = Pattern.compile("\\d+");
        Matcher digitMatcher = digitPattern.matcher("There are 123 apples and 456 oranges");
        
        System.out.println("Numbers found:");
        while (digitMatcher.find()) {
            System.out.println("  " + digitMatcher.group() + " at position " + digitMatcher.start());
        }
        
        // Pattern flags
        System.out.println("\n4. Pattern Flags:");
        String caseText = "Java is Great. JAVA is Powerful. java is Popular.";
        
        // Case insensitive matching
        Pattern casePattern = Pattern.compile("java", Pattern.CASE_INSENSITIVE);
        Matcher caseMatcher = casePattern.matcher(caseText);
        
        System.out.println("Case-insensitive matches for 'java':");
        while (caseMatcher.find()) {
            System.out.println("  " + caseMatcher.group() + " at position " + caseMatcher.start());
        }
        
        // Multiline flag
        String multilineText = "First line\nSecond line\nThird line";
        Pattern multilinePattern = Pattern.compile("^.*line$", Pattern.MULTILINE);
        Matcher multilineMatcher = multilinePattern.matcher(multilineText);
        
        System.out.println("\nMultiline matches:");
        while (multilineMatcher.find()) {
            System.out.println("  " + multilineMatcher.group());
        }
        
        // Capturing groups
        System.out.println("\n5. Capturing Groups:");
        String emailText = "Contact us at support@example.com or sales@company.org";
        Pattern emailPattern = Pattern.compile("([a-zA-Z0-9._%+-]+)@([a-zA-Z0-9.-]+\\.[a-zA-Z]{2,})");
        Matcher emailMatcher = emailPattern.matcher(emailText);
        
        System.out.println("Email addresses found:");
        while (emailMatcher.find()) {
            System.out.println("  Full email: " + emailMatcher.group(0));
            System.out.println("  Username: " + emailMatcher.group(1));
            System.out.println("  Domain: " + emailMatcher.group(2));
        }
        
        // Named capturing groups (Java 7+)
        System.out.println("\n6. Named Capturing Groups:");
        Pattern namedPattern = Pattern.compile("(?<username>[a-zA-Z0-9._%+-]+)@(?<domain>[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,})");
        Matcher namedMatcher = namedPattern.matcher("admin@website.com");
        
        if (namedMatcher.find()) {
            System.out.println("Username: " + namedMatcher.group("username"));
            System.out.println("Domain: " + namedMatcher.group("domain"));
        }
        
        // String methods with regex
        System.out.println("\n7. String Methods with Regex:");
        String sentence = "The quick-brown fox, jumps over; the lazy dog.";
        
        // Split with regex
        String[] words = sentence.split("[\\s,.;-]+");
        System.out.println("Words after splitting:");
        for (String word : words) {
            if (!word.isEmpty()) {
                System.out.println("  " + word);
            }
        }
        
        // Replace with regex
        String replaced = sentence.replaceAll("[,.;]", "");
        System.out.println("\nAfter removing punctuation: " + replaced);
        
        String replaced2 = sentence.replaceAll("\\b\\w{4}\\b", "****");
        System.out.println("After replacing 4-letter words: " + replaced2);
        
        // Validation examples
        System.out.println("\n8. Validation Examples:");
        validateEmail("test@example.com");
        validateEmail("invalid.email");
        
        validatePhoneNumber("123-456-7890");
        validatePhoneNumber("1234567890");
        validatePhoneNumber("123-45-6789");
        
        validatePassword("Password123!");
        validatePassword("weak");
        
        // Common regex patterns
        System.out.println("\n9. Common Regex Patterns:");
        demonstrateCommonPatterns();
    }
    
    public static void validateEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                           "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        
        System.out.println("Email '" + email + "' is " + 
                          (matcher.matches() ? "valid" : "invalid"));
    }
    
    public static void validatePhoneNumber(String phone) {
        // US phone number patterns
        String phoneRegex = "^(\\+1\\s?)?\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}$";
        Pattern pattern = Pattern.compile(phoneRegex);
        Matcher matcher = pattern.matcher(phone);
        
        System.out.println("Phone '" + phone + "' is " + 
                          (matcher.matches() ? "valid" : "invalid"));
    }
    
    public static void validatePassword(String password) {
        // At least 8 characters, one uppercase, one lowercase, one digit, one special character
        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        Pattern pattern = Pattern.compile(passwordRegex);
        Matcher matcher = pattern.matcher(password);
        
        System.out.println("Password '" + password + "' is " + 
                          (matcher.matches() ? "valid" : "invalid"));
    }
    
    public static void demonstrateCommonPatterns() {
        String text = "Visit https://www.example.com or http://test.org for more info. " +
                     "Call us at 123-456-7890 or email support@example.com. " +
                     "Prices: $19.99, $123.45, $1,234.56";
        
        // URLs
        Pattern urlPattern = Pattern.compile("https?://[\\w.-]+(?:\\.[\\w\\.-]+)+[\\w\\-\\._~:/?#\\[\\]@!\\$&'\\(\\)\\*\\+,;=.%]+";
        Matcher urlMatcher = urlPattern.matcher(text);
        System.out.println("URLs found:");
        while (urlMatcher.find()) {
            System.out.println("  " + urlMatcher.group());
        }
        
        // Email addresses
        Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Matcher emailMatcher = emailPattern.matcher(text);
        System.out.println("Emails found:");
        while (emailMatcher.find()) {
            System.out.println("  " + emailMatcher.group());
        }
        
        // Phone numbers
        Pattern phonePattern = Pattern.compile("\\d{3}-\\d{3}-\\d{4}");
        Matcher phoneMatcher = phonePattern.matcher(text);
        System.out.println("Phone numbers found:");
        while (phoneMatcher.find()) {
            System.out.println("  " + phoneMatcher.group());
        }
        
        // Currency amounts
        Pattern currencyPattern = Pattern.compile("\\$\\d{1,3}(?:,\\d{3})*(?:\\.\\d{2})?");
        Matcher currencyMatcher = currencyPattern.matcher(text);
        System.out.println("Currency amounts found:");
        while (currencyMatcher.find()) {
            System.out.println("  " + currencyMatcher.group());
        }
    }
}