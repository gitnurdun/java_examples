/**
 * Security and Cryptography in Java
 * 
 * This example demonstrates security and cryptography concepts:
 * 1. MessageDigest for hashing
 * 2. Symmetric encryption (AES)
 * 3. Asymmetric encryption (RSA)
 * 4. Digital signatures
 * 5. Secure random number generation
 * 6. Secure coding practices
 * 7. Password hashing
 */
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class SecurityAndCryptography {
    public static void main(String[] args) {
        System.out.println("Security and Cryptography in Java:");
        
        // Message Digest (Hashing)
        System.out.println("\n1. Message Digest (Hashing):");
        demonstrateMessageDigest();
        
        // Symmetric Encryption (AES)
        System.out.println("\n2. Symmetric Encryption (AES):");
        demonstrateSymmetricEncryption();
        
        // Asymmetric Encryption (RSA)
        System.out.println("\n3. Asymmetric Encryption (RSA):");
        demonstrateAsymmetricEncryption();
        
        // Digital Signatures
        System.out.println("\n4. Digital Signatures:");
        demonstrateDigitalSignatures();
        
        // Secure Random Number Generation
        System.out.println("\n5. Secure Random Number Generation:");
        demonstrateSecureRandom();
        
        // Password Hashing
        System.out.println("\n6. Password Hashing:");
        demonstratePasswordHashing();
        
        // Secure Coding Practices
        System.out.println("\n7. Secure Coding Practices:");
        demonstrateSecureCodingPractices();
    }
    
    public static void demonstrateMessageDigest() {
        try {
            System.out.println("Hashing examples:");
            
            String message = "Hello, World!";
            System.out.println("Original message: " + message);
            
            // MD5 (not recommended for security, shown for completeness)
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] md5Hash = md5.digest(message.getBytes(StandardCharsets.UTF_8));
            System.out.println("MD5: " + bytesToHex(md5Hash));
            
            // SHA-256 (recommended)
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] sha256Hash = sha256.digest(message.getBytes(StandardCharsets.UTF_8));
            System.out.println("SHA-256: " + bytesToHex(sha256Hash));
            
            // SHA-512
            MessageDigest sha512 = MessageDigest.getInstance("SHA-512");
            byte[] sha512Hash = sha512.digest(message.getBytes(StandardCharsets.UTF_8));
            System.out.println("SHA-512: " + bytesToHex(sha512Hash));
            
        } catch (NoSuchAlgorithmException e) {
            System.out.println("Algorithm not available: " + e.getMessage());
        }
    }
    
    public static void demonstrateSymmetricEncryption() {
        try {
            System.out.println("AES Symmetric Encryption:");
            
            String originalMessage = "This is a secret message";
            System.out.println("Original message: " + originalMessage);
            
            // Generate AES key
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(256); // 256-bit key
            SecretKey secretKey = keyGen.generateKey();
            
            // Create cipher
            Cipher cipher = Cipher.getInstance("AES");
            
            // Encrypt
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(originalMessage.getBytes(StandardCharsets.UTF_8));
            String encryptedMessage = Base64.getEncoder().encodeToString(encryptedBytes);
            System.out.println("Encrypted message: " + encryptedMessage);
            
            // Decrypt
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
            String decryptedMessage = new String(decryptedBytes, StandardCharsets.UTF_8);
            System.out.println("Decrypted message: " + decryptedMessage);
            
        } catch (Exception e) {
            System.out.println("Encryption error: " + e.getMessage());
        }
    }
    
    public static void demonstrateAsymmetricEncryption() {
        try {
            System.out.println("RSA Asymmetric Encryption:");
            
            String originalMessage = "Secret message for RSA";
            System.out.println("Original message: " + originalMessage);
            
            // Generate RSA key pair
            KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
            keyPairGen.initialize(2048); // 2048-bit key
            KeyPair keyPair = keyPairGen.generateKeyPair();
            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();
            
            // Create cipher
            Cipher cipher = Cipher.getInstance("RSA");
            
            // Encrypt with public key
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            byte[] encryptedBytes = cipher.doFinal(originalMessage.getBytes(StandardCharsets.UTF_8));
            String encryptedMessage = Base64.getEncoder().encodeToString(encryptedBytes);
            System.out.println("Encrypted with public key: " + encryptedMessage);
            
            // Decrypt with private key
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
            String decryptedMessage = new String(decryptedBytes, StandardCharsets.UTF_8);
            System.out.println("Decrypted with private key: " + decryptedMessage);
            
        } catch (Exception e) {
            System.out.println("RSA encryption error: " + e.getMessage());
        }
    }
    
    public static void demonstrateDigitalSignatures() {
        try {
            System.out.println("Digital Signatures:");
            
            String message = "Important document to sign";
            System.out.println("Message to sign: " + message);
            
            // Generate key pair
            KeyPairGenerator keyPairGen = KeyPairGenerator.getInstance("RSA");
            keyPairGen.initialize(2048);
            KeyPair keyPair = keyPairGen.generateKeyPair();
            
            // Create signature
            Signature signature = Signature.getInstance("SHA256withRSA");
            
            // Sign the message
            signature.initSign(keyPair.getPrivate());
            signature.update(message.getBytes(StandardCharsets.UTF_8));
            byte[] digitalSignature = signature.sign();
            String signatureString = Base64.getEncoder().encodeToString(digitalSignature);
            System.out.println("Digital signature: " + signatureString);
            
            // Verify the signature
            signature.initVerify(keyPair.getPublic());
            signature.update(message.getBytes(StandardCharsets.UTF_8));
            boolean isVerified = signature.verify(Base64.getDecoder().decode(signatureString));
            System.out.println("Signature verified: " + isVerified);
            
            // Try to verify with tampered message
            signature.initVerify(keyPair.getPublic());
            signature.update("Tampered message".getBytes(StandardCharsets.UTF_8));
            boolean isVerifiedTampered = signature.verify(Base64.getDecoder().decode(signatureString));
            System.out.println("Tampered message signature verified: " + isVerifiedTampered);
            
        } catch (Exception e) {
            System.out.println("Digital signature error: " + e.getMessage());
        }
    }
    
    public static void demonstrateSecureRandom() {
        System.out.println("Secure Random Number Generation:");
        
        // SecureRandom (cryptographically strong)
        SecureRandom secureRandom = new SecureRandom();
        
        // Generate random integers
        System.out.println("Secure random integers:");
        for (int i = 0; i < 5; i++) {
            System.out.println("  " + secureRandom.nextInt(100));
        }
        
        // Generate random bytes
        byte[] randomBytes = new byte[16];
        secureRandom.nextBytes(randomBytes);
        System.out.println("Random bytes: " + bytesToHex(randomBytes));
        
        // Generate random string (for tokens, etc.)
        String randomString = generateRandomString(32);
        System.out.println("Random string: " + randomString);
    }
    
    public static void demonstratePasswordHashing() {
        try {
            System.out.println("Password Hashing:");
            
            String password = "MySecretPassword123!";
            System.out.println("Original password: " + password);
            
            // Generate salt
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);
            System.out.println("Salt: " + bytesToHex(salt));
            
            // Hash password with salt using PBKDF2
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 256);
            SecretKey secret = new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");
            String hashedPassword = Base64.getEncoder().encodeToString(secret.getEncoded());
            System.out.println("Hashed password: " + hashedPassword);
            
            // Verify password
            System.out.println("Password verification:");
            boolean isValid = verifyPassword(password, hashedPassword, salt);
            System.out.println("Valid password: " + isValid);
            
            boolean isInvalid = verifyPassword("WrongPassword", hashedPassword, salt);
            System.out.println("Invalid password: " + isInvalid);
            
        } catch (Exception e) {
            System.out.println("Password hashing error: " + e.getMessage());
        }
    }
    
    public static boolean verifyPassword(String password, String hashedPassword, byte[] salt) {
        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 65536, 256);
            SecretKey secret = new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");
            String newHash = Base64.getEncoder().encodeToString(secret.getEncoded());
            return Arrays.equals(Base64.getDecoder().decode(hashedPassword), 
                               Base64.getDecoder().decode(newHash));
        } catch (Exception e) {
            return false;
        }
    }
    
    public static void demonstrateSecureCodingPractices() {
        System.out.println("Secure Coding Practices:");
        
        // 1. Input validation
        System.out.println("1. Input validation:");
        String userInput = "<script>alert('XSS')</script>";
        String sanitizedInput = sanitizeInput(userInput);
        System.out.println("Sanitized input: " + sanitizedInput);
        
        // 2. SQL injection prevention (use PreparedStatement, not shown here)
        System.out.println("2. Use PreparedStatement to prevent SQL injection");
        
        // 3. Secure configuration
        System.out.println("3. Secure configuration:");
        System.out.println("   - Store secrets in environment variables or secure vaults");
        System.out.println("   - Use configuration files with restricted permissions");
        
        // 4. Error handling
        System.out.println("4. Secure error handling:");
        System.out.println("   - Don't expose sensitive information in error messages");
        System.out.println("   - Log errors securely");
        
        // 5. Session management
        System.out.println("5. Session management:");
        System.out.println("   - Use secure session tokens");
        System.out.println("   - Implement proper session timeout");
        
        // 6. Access control
        System.out.println("6. Access control:");
        System.out.println("   - Implement proper authentication and authorization");
        System.out.println("   - Use role-based access control (RBAC)");
    }
    
    // Utility method to convert bytes to hex string
    public static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
    
    // Utility method to generate random string
    public static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        
        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }
        
        return sb.toString();
    }
    
    // Simple input sanitization (for demonstration)
    public static String sanitizeInput(String input) {
        if (input == null) return null;
        return input.replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }
}