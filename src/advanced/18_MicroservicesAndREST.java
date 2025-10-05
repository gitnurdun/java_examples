/**
 * Microservices and REST APIs in Java
 * 
 * This example demonstrates microservices and REST API concepts:
 * 1. REST principles
 * 2. HTTP methods and status codes
 * 3. JSON handling
 * 4. API design patterns
 * 5. Service discovery concepts
 * 6. Circuit breaker pattern
 * 7. Containerization concepts
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
import java.time.*;
import java.net.*;
import java.io.*;

// Simple REST resource representation
class User {
    private Long id;
    private String name;
    private String email;
    private LocalDateTime createdAt;
    
    public User() {}  // Default constructor for JSON serialization
    
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + 
               "', createdAt=" + createdAt + "}";
    }
}

// Simple in-memory repository
class UserRepository {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
    
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
    
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        users.put(user.getId(), user);
        return user;
    }
    
    public boolean deleteById(Long id) {
        return users.remove(id) != null;
    }
    
    public List<User> findByName(String name) {
        return users.values().stream()
            .filter(user -> user.getName().contains(name))
            .collect(Collectors.toList());
    }
}

// Simple REST controller (conceptual)
class UserController {
    private final UserRepository repository = new UserRepository();
    
    // GET /users
    public List<User> getAllUsers() {
        System.out.println("GET /users");
        return repository.findAll();
    }
    
    // GET /users/{id}
    public Optional<User> getUserById(Long id) {
        System.out.println("GET /users/" + id);
        return repository.findById(id);
    }
    
    // POST /users
    public User createUser(User user) {
        System.out.println("POST /users - " + user);
        return repository.save(user);
    }
    
    // PUT /users/{id}
    public Optional<User> updateUser(Long id, User user) {
        System.out.println("PUT /users/" + id + " - " + user);
        if (repository.findById(id).isPresent()) {
            user.setId(id);
            return Optional.of(repository.save(user));
        }
        return Optional.empty();
    }
    
    // DELETE /users/{id}
    public boolean deleteUser(Long id) {
        System.out.println("DELETE /users/" + id);
        return repository.deleteById(id);
    }
    
    // GET /users?name={name}
    public List<User> getUsersByName(String name) {
        System.out.println("GET /users?name=" + name);
        return repository.findByName(name);
    }
}

// Circuit breaker pattern
class CircuitBreaker {
    private final int failureThreshold;
    private final long timeout;
    private int failureCount = 0;
    private long lastFailureTime = 0;
    private State state = State.CLOSED;
    
    enum State {
        CLOSED, OPEN, HALF_OPEN
    }
    
    public CircuitBreaker(int failureThreshold, long timeout) {
        this.failureThreshold = failureThreshold;
        this.timeout = timeout;
    }
    
    public <T> T call(Supplier<T> operation) throws Exception {
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - lastFailureTime > timeout) {
                state = State.HALF_OPEN;
            } else {
                throw new RuntimeException("Circuit breaker is OPEN");
            }
        }
        
        try {
            T result = operation.get();
            onSuccess();
            return result;
        } catch (Exception e) {
            onFailure();
            throw e;
        }
    }
    
    private void onSuccess() {
        failureCount = 0;
        state = State.CLOSED;
    }
    
    private void onFailure() {
        failureCount++;
        lastFailureTime = System.currentTimeMillis();
        if (failureCount >= failureThreshold) {
            state = State.OPEN;
        }
    }
    
    public State getState() {
        return state;
    }
}

// Simple load balancer
class LoadBalancer {
    private final List<String> servers;
    private int currentIndex = 0;
    
    public LoadBalancer(List<String> servers) {
        this.servers = new ArrayList<>(servers);
    }
    
    public synchronized String getNextServer() {
        if (servers.isEmpty()) {
            throw new RuntimeException("No servers available");
        }
        
        String server = servers.get(currentIndex);
        currentIndex = (currentIndex + 1) % servers.size();
        return server;
    }
    
    public void addServer(String server) {
        servers.add(server);
    }
    
    public void removeServer(String server) {
        servers.remove(server);
        if (currentIndex >= servers.size()) {
            currentIndex = 0;
        }
    }
}

public class MicroservicesAndREST {
    public static void main(String[] args) {
        System.out.println("Microservices and REST APIs in Java:");
        
        // REST API concepts
        System.out.println("\n1. REST API Concepts:");
        demonstrateRESTConcepts();
        
        // HTTP methods and status codes
        System.out.println("\n2. HTTP Methods and Status Codes:");
        demonstrateHTTPConcepts();
        
        // API design patterns
        System.out.println("\n3. API Design Patterns:");
        demonstrateAPIDesign();
        
        // Circuit breaker pattern
        System.out.println("\n4. Circuit Breaker Pattern:");
        demonstrateCircuitBreaker();
        
        // Load balancing
        System.out.println("\n5. Load Balancing:");
        demonstrateLoadBalancing();
        
        // Microservices concepts
        System.out.println("\n6. Microservices Concepts:");
        demonstrateMicroservices();
        
        // Containerization concepts
        System.out.println("\n7. Containerization Concepts:");
        demonstrateContainerization();
    }
    
    public static void demonstrateRESTConcepts() {
        System.out.println("REST principles:");
        
        UserController controller = new UserController();
        
        // Create users
        User user1 = new User(null, "Alice Johnson", "alice@example.com");
        User user2 = new User(null, "Bob Smith", "bob@example.com");
        
        User createdUser1 = controller.createUser(user1);
        User createdUser2 = controller.createUser(user2);
        
        System.out.println("Created users:");
        System.out.println("  " + createdUser1);
        System.out.println("  " + createdUser2);
        
        // Get all users
        List<User> allUsers = controller.getAllUsers();
        System.out.println("\nAll users:");
        allUsers.forEach(user -> System.out.println("  " + user));
        
        // Get user by ID
        Optional<User> foundUser = controller.getUserById(createdUser1.getId());
        System.out.println("\nFound user: " + foundUser.orElse(null));
        
        // Update user
        User updatedUser = new User(null, "Alice Johnson Updated", "alice.updated@example.com");
        Optional<User> result = controller.updateUser(createdUser1.getId(), updatedUser);
        System.out.println("\nUpdated user: " + result.orElse(null));
        
        // Search users by name
        List<User> foundUsers = controller.getUsersByName("Alice");
        System.out.println("\nUsers with 'Alice' in name:");
        foundUsers.forEach(user -> System.out.println("  " + user));
        
        // Delete user
        boolean deleted = controller.deleteUser(createdUser2.getId());
        System.out.println("\nUser deleted: " + deleted);
        
        // Get all users after deletion
        List<User> remainingUsers = controller.getAllUsers();
        System.out.println("\nRemaining users:");
        remainingUsers.forEach(user -> System.out.println("  " + user));
    }
    
    public static void demonstrateHTTPConcepts() {
        System.out.println("HTTP methods and status codes:");
        
        System.out.println("GET - Retrieve resource");
        System.out.println("  Status codes: 200 (OK), 404 (Not Found)");
        
        System.out.println("POST - Create resource");
        System.out.println("  Status codes: 201 (Created), 400 (Bad Request)");
        
        System.out.println("PUT - Update resource");
        System.out.println("  Status codes: 200 (OK), 204 (No Content)");
        
        System.out.println("DELETE - Delete resource");
        System.out.println("  Status codes: 200 (OK), 204 (No Content), 404 (Not Found)");
        
        System.out.println("PATCH - Partial update");
        System.out.println("  Status codes: 200 (OK), 400 (Bad Request)");
        
        System.out.println("\nCommon HTTP status codes:");
        System.out.println("200 OK - Request successful");
        System.out.println("201 Created - Resource created");
        System.out.println("400 Bad Request - Invalid request");
        System.out.println("401 Unauthorized - Authentication required");
        System.out.println("403 Forbidden - Access denied");
        System.out.println("404 Not Found - Resource not found");
        System.out.println("500 Internal Server Error - Server error");
        System.out.println("503 Service Unavailable - Service temporarily unavailable");
    }
    
    public static void demonstrateAPIDesign() {
        System.out.println("API design patterns:");
        
        System.out.println("1. Resource-based URLs:");
        System.out.println("   GET /api/users");
        System.out.println("   GET /api/users/123");
        System.out.println("   POST /api/users");
        System.out.println("   PUT /api/users/123");
        System.out.println("   DELETE /api/users/123");
        
        System.out.println("\n2. Versioning:");
        System.out.println("   /api/v1/users");
        System.out.println("   /api/v2/users");
        
        System.out.println("\n3. Filtering and pagination:");
        System.out.println("   GET /api/users?name=alice&age=30");
        System.out.println("   GET /api/users?page=1&size=10");
        
        System.out.println("\n4. Error handling:");
        System.out.println("   {");
        System.out.println("     \"error\": \"Invalid input\",");
        System.out.println("     \"code\": 400,");
        System.out.println("     \"message\": \"Name is required\"");
        System.out.println("   }");
        
        System.out.println("\n5. HATEOAS (Hypermedia):");
        System.out.println("   {");
        System.out.println("     \"id\": 123,");
        System.out.println("     \"name\": \"Alice\",");
        System.out.println("     \"links\": [");
        System.out.println("       {\"rel\": \"self\", \"href\": \"/api/users/123\"},");
        System.out.println("       {\"rel\": \"update\", \"href\": \"/api/users/123\"}");
        System.out.println("     ]");
        System.out.println("   }");
    }
    
    public static void demonstrateCircuitBreaker() {
        System.out.println("Circuit breaker pattern:");
        
        CircuitBreaker circuitBreaker = new CircuitBreaker(3, 5000); // 3 failures, 5s timeout
        
        // Simulate service calls
        for (int i = 0; i < 10; i++) {
            try {
                String result = circuitBreaker.call(() -> {
                    // Simulate service call that sometimes fails
                    if (Math.random() < 0.7) {  // 70% failure rate
                        throw new RuntimeException("Service unavailable");
                    }
                    return "Success";
                });
                System.out.println("Call " + (i+1) + ": " + result);
            } catch (Exception e) {
                System.out.println("Call " + (i+1) + ": Failed - " + e.getMessage() + 
                                 " (Circuit breaker state: " + circuitBreaker.getState() + ")");
            }
            
            // Wait a bit between calls
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void demonstrateLoadBalancing() {
        System.out.println("Load balancing:");
        
        List<String> servers = Arrays.asList(
            "server1:8080",
            "server2:8080",
            "server3:8080"
        );
        
        LoadBalancer loadBalancer = new LoadBalancer(servers);
        
        System.out.println("Distributing requests across servers:");
        for (int i = 1; i <= 10; i++) {
            String server = loadBalancer.getNextServer();
            System.out.println("Request " + i + " -> " + server);
        }
        
        // Add a new server
        loadBalancer.addServer("server4:8080");
        System.out.println("\nAfter adding server4:");
        for (int i = 1; i <= 4; i++) {
            String server = loadBalancer.getNextServer();
            System.out.println("Request " + i + " -> " + server);
        }
    }
    
    public static void demonstrateMicroservices() {
        System.out.println("Microservices concepts:");
        
        System.out.println("1. Service decomposition:");
        System.out.println("   - User Service");
        System.out.println("   - Order Service");
        System.out.println("   - Payment Service");
        System.out.println("   - Inventory Service");
        
        System.out.println("\n2. Communication patterns:");
        System.out.println("   - REST/HTTP");
        System.out.println("   - Message queues (RabbitMQ, Kafka)");
        System.out.println("   - gRPC");
        System.out.println("   - Service mesh (Istio, Linkerd)");
        
        System.out.println("\n3. Data management:");
        System.out.println("   - Database per service");
        System.out.println("   - Shared database (anti-pattern)");
        System.out.println("   - Event sourcing");
        System.out.println("   - CQRS (Command Query Responsibility Segregation)");
        
        System.out.println("\n4. Deployment patterns:");
        System.out.println("   - Containerization (Docker)");
        System.out.println("   - Orchestration (Kubernetes)");
        System.out.println("   - Blue-green deployment");
        System.out.println("   - Canary deployment");
        
        System.out.println("\n5. Observability:");
        System.out.println("   - Logging");
        System.out.println("   - Monitoring (Prometheus, Grafana)");
        System.out.println("   - Distributed tracing (Jaeger, Zipkin)");
        System.out.println("   - Health checks");
    }
    
    public static void demonstrateContainerization() {
        System.out.println("Containerization concepts:");
        
        System.out.println("Dockerfile example:");
        System.out.println("```dockerfile");
        System.out.println("FROM openjdk:11-jre-slim");
        System.out.println("COPY target/myapp.jar app.jar");
        System.out.println("EXPOSE 8080");
        System.out.println("ENTRYPOINT [\"java\", \"-jar\", \"/app.jar\"]");
        System.out.println("```");
        
        System.out.println("\nDocker commands:");
        System.out.println("  docker build -t myapp .");
        System.out.println("  docker run -p 8080:8080 myapp");
        System.out.println("  docker ps");
        System.out.println("  docker logs <container-id>");
        
        System.out.println("\nKubernetes concepts:");
        System.out.println("  kubectl apply -f deployment.yaml");
        System.out.println("  kubectl get pods");
        System.out.println("  kubectl scale deployment myapp --replicas=3");
        System.out.println("  kubectl expose deployment myapp --port=8080");
        
        System.out.println("\nBenefits of containerization:");
        System.out.println("  - Consistent environments");
        System.out.println("  - Easy deployment");
        System.out.println("  - Resource isolation");
        System.out.println("  - Scalability");
        System.out.println("  - Portability");
    }
}