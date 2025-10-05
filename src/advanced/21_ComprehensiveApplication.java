/**
 * Comprehensive Java Application Example
 * 
 * This example demonstrates a complete Java application integrating multiple concepts:
 * 1. Object-oriented design
 * 2. Collections and streams
 * 3. Exception handling
 * 4. File I/O
 * 5. Multithreading
 * 6. Design patterns
 * 7. Functional programming
 * 8. Modern Java features
 * 9. Best practices
 */
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
import java.time.*;
import java.nio.file.*;
import java.io.*;
import java.util.function.*;

// Domain model - Immutable entity
final class Employee {
    private final Long id;
    private final String name;
    private final String department;
    private final double salary;
    private final LocalDate hireDate;
    
    public Employee(Long id, String name, String department, double salary, LocalDate hireDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.hireDate = hireDate;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public LocalDate getHireDate() { return hireDate; }
    
    public int getYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', department='" + department + 
               "', salary=" + salary + ", hireDate=" + hireDate + "}";
    }
}

// Repository pattern
interface EmployeeRepository {
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    Employee save(Employee employee);
    boolean deleteById(Long id);
    List<Employee> findByDepartment(String department);
}

// In-memory implementation
class InMemoryEmployeeRepository implements EmployeeRepository {
    private final Map<Long, Employee> employees = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }
    
    @Override
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }
    
    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            Employee newEmployee = new Employee(
                idGenerator.getAndIncrement(),
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getHireDate()
            );
            employees.put(newEmployee.getId(), newEmployee);
            return newEmployee;
        } else {
            employees.put(employee.getId(), employee);
            return employee;
        }
    }
    
    @Override
    public boolean deleteById(Long id) {
        return employees.remove(id) != null;
    }
    
    @Override
    public List<Employee> findByDepartment(String department) {
        return employees.values().stream()
            .filter(emp -> emp.getDepartment().equals(department))
            .collect(Collectors.toList());
    }
}

// Service layer with business logic
class EmployeeService {
    private final EmployeeRepository repository;
    
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }
    
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
    
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }
    
    public Employee createEmployee(String name, String department, double salary) {
        Employee employee = new Employee(
            null,
            name,
            department,
            salary,
            LocalDate.now()
        );
        return repository.save(employee);
    }
    
    public Optional<Employee> updateEmployee(Long id, String name, String department, double salary) {
        return repository.findById(id).map(existing -> {
            Employee updated = new Employee(
                id,
                name != null ? name : existing.getName(),
                department != null ? department : existing.getDepartment(),
                salary > 0 ? salary : existing.getSalary(),
                existing.getHireDate()
            );
            return repository.save(updated);
        });
    }
    
    public boolean deleteEmployee(Long id) {
        return repository.deleteById(id);
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return repository.findByDepartment(department);
    }
    
    public double calculateAverageSalary() {
        return repository.findAll().stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);
    }
    
    public Map<String, Double> getAverageSalaryByDepartment() {
        return repository.findAll().stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
    }
    
    public List<Employee> getTopPaidEmployees(int limit) {
        return repository.findAll().stream()
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .limit(limit)
            .collect(Collectors.toList());
    }
    
    public List<Employee> getLongestServingEmployees(int limit) {
        return repository.findAll().stream()
            .sorted(Comparator.comparing(Employee::getYearsOfService).reversed())
            .limit(limit)
            .collect(Collectors.toList());
    }
}

// Observer pattern for notifications
interface EmployeeObserver {
    void onEmployeeCreated(Employee employee);
    void onEmployeeUpdated(Employee employee);
    void onEmployeeDeleted(Long employeeId);
}

class EmailNotificationService implements EmployeeObserver {
    @Override
    public void onEmployeeCreated(Employee employee) {
        System.out.println("[EMAIL] New employee created: " + employee.getName());
    }
    
    @Override
    public void onEmployeeUpdated(Employee employee) {
        System.out.println("[EMAIL] Employee updated: " + employee.getName());
    }
    
    @Override
    public void onEmployeeDeleted(Long employeeId) {
        System.out.println("[EMAIL] Employee deleted: " + employeeId);
    }
}

class LoggingService implements EmployeeObserver {
    @Override
    public void onEmployeeCreated(Employee employee) {
        System.out.println("[LOG] Employee created at " + LocalDateTime.now() + ": " + employee);
    }
    
    @Override
    public void onEmployeeUpdated(Employee employee) {
        System.out.println("[LOG] Employee updated at " + LocalDateTime.now() + ": " + employee);
    }
    
    @Override
    public void onEmployeeDeleted(Long employeeId) {
        System.out.println("[LOG] Employee deleted at " + LocalDateTime.now() + ": " + employeeId);
    }
}

// Subject in observer pattern
class EmployeeEventManager {
    private final List<EmployeeObserver> observers = new ArrayList<>();
    
    public void addObserver(EmployeeObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(EmployeeObserver observer) {
        observers.remove(observer);
    }
    
    public void notifyEmployeeCreated(Employee employee) {
        observers.forEach(observer -> observer.onEmployeeCreated(employee));
    }
    
    public void notifyEmployeeUpdated(Employee employee) {
        observers.forEach(observer -> observer.onEmployeeUpdated(employee));
    }
    
    public void notifyEmployeeDeleted(Long employeeId) {
        observers.forEach(observer -> observer.onEmployeeDeleted(employeeId));
    }
}

// Decorator pattern for employee service
abstract class EmployeeServiceDecorator implements EmployeeServiceInterface {
    protected final EmployeeServiceInterface service;
    
    public EmployeeServiceDecorator(EmployeeServiceInterface service) {
        this.service = service;
    }
    
    @Override
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }
    
    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return service.getEmployeeById(id);
    }
    
    @Override
    public Employee createEmployee(String name, String department, double salary) {
        return service.createEmployee(name, department, salary);
    }
    
    @Override
    public Optional<Employee> updateEmployee(Long id, String name, String department, double salary) {
        return service.updateEmployee(id, name, department, salary);
    }
    
    @Override
    public boolean deleteEmployee(Long id) {
        return service.deleteEmployee(id);
    }
    
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return service.getEmployeesByDepartment(department);
    }
    
    @Override
    public double calculateAverageSalary() {
        return service.calculateAverageSalary();
    }
    
    @Override
    public Map<String, Double> getAverageSalaryByDepartment() {
        return service.getAverageSalaryByDepartment();
    }
    
    @Override
    public List<Employee> getTopPaidEmployees(int limit) {
        return service.getTopPaidEmployees(limit);
    }
    
    @Override
    public List<Employee> getLongestServingEmployees(int limit) {
        return service.getLongestServingEmployees(limit);
    }
}

interface EmployeeServiceInterface {
    List<Employee> getAllEmployees();
    Optional<Employee> getEmployeeById(Long id);
    Employee createEmployee(String name, String department, double salary);
    Optional<Employee> updateEmployee(Long id, String name, String department, double salary);
    boolean deleteEmployee(Long id);
    List<Employee> getEmployeesByDepartment(String department);
    double calculateAverageSalary();
    Map<String, Double> getAverageSalaryByDepartment();
    List<Employee> getTopPaidEmployees(int limit);
    List<Employee> getLongestServingEmployees(int limit);
}

// Caching decorator
class CachingEmployeeService extends EmployeeServiceDecorator {
    private final Map<Long, Employee> cache = new ConcurrentHashMap<>();
    private final Map<String, List<Employee>> departmentCache = new ConcurrentHashMap<>();
    private volatile boolean cacheValid = true;
    
    public CachingEmployeeService(EmployeeServiceInterface service) {
        super(service);
    }
    
    @Override
    public Employee createEmployee(String name, String department, double salary) {
        Employee employee = super.createEmployee(name, department, salary);
        cache.put(employee.getId(), employee);
        invalidateCache();
        return employee;
    }
    
    @Override
    public Optional<Employee> updateEmployee(Long id, String name, String department, double salary) {
        Optional<Employee> result = super.updateEmployee(id, name, department, salary);
        result.ifPresent(emp -> cache.put(id, emp));
        invalidateCache();
        return result;
    }
    
    @Override
    public boolean deleteEmployee(Long id) {
        boolean result = super.deleteEmployee(id);
        if (result) {
            cache.remove(id);
            invalidateCache();
        }
        return result;
    }
    
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        if (cacheValid && departmentCache.containsKey(department)) {
            System.out.println("[CACHE] Serving department employees from cache");
            return new ArrayList<>(departmentCache.get(department));
        }
        
        List<Employee> employees = super.getEmployeesByDepartment(department);
        departmentCache.put(department, new ArrayList<>(employees));
        return employees;
    }
    
    private void invalidateCache() {
        cacheValid = false;
        departmentCache.clear();
    }
}

// Main application class
public class ComprehensiveApplication {
    public static void main(String[] args) {
        System.out.println("Comprehensive Java Application Example:");
        System.out.println("=====================================");
        
        // Initialize components
        EmployeeRepository repository = new InMemoryEmployeeRepository();
        EmployeeService service = new EmployeeService(repository);
        EmployeeEventManager eventManager = new EmployeeEventManager();
        
        // Add observers
        eventManager.addObserver(new EmailNotificationService());
        eventManager.addObserver(new LoggingService());
        
        // Wrap service with caching decorator
        EmployeeServiceInterface cachedService = new CachingEmployeeService(service);
        
        // Demonstrate application functionality
        demonstrateApplication(cachedService, eventManager);
        
        System.out.println("\nApplication demonstration completed!");
    }
    
    public static void demonstrateApplication(EmployeeServiceInterface service, 
                                            EmployeeEventManager eventManager) {
        System.out.println("\n1. Creating sample employees:");
        
        // Create sample employees
        Employee emp1 = service.createEmployee("Alice Johnson", "Engineering", 85000);
        eventManager.notifyEmployeeCreated(emp1);
        
        Employee emp2 = service.createEmployee("Bob Smith", "Marketing", 65000);
        eventManager.notifyEmployeeCreated(emp2);
        
        Employee emp3 = service.createEmployee("Charlie Brown", "Engineering", 90000);
        eventManager.notifyEmployeeCreated(emp3);
        
        Employee emp4 = service.createEmployee("Diana Prince", "HR", 70000);
        eventManager.notifyEmployeeCreated(emp4);
        
        Employee emp5 = service.createEmployee("Eve Wilson", "Engineering", 95000);
        eventManager.notifyEmployeeCreated(emp5);
        
        System.out.println("\n2. Retrieving all employees:");
        List<Employee> allEmployees = service.getAllEmployees();
        allEmployees.forEach(System.out::println);
        
        System.out.println("\n3. Finding employee by ID:");
        Optional<Employee> foundEmployee = service.getEmployeeById(emp1.getId());
        foundEmployee.ifPresent(emp -> System.out.println("Found: " + emp));
        
        System.out.println("\n4. Updating employee:");
        Optional<Employee> updatedEmployee = service.updateEmployee(
            emp2.getId(), 
            "Bob Smith Jr.", 
            null,  // Keep same department
            70000   // New salary
        );
        updatedEmployee.ifPresent(emp -> {
            System.out.println("Updated: " + emp);
            eventManager.notifyEmployeeUpdated(emp);
        });
        
        System.out.println("\n5. Employees by department (with caching):");
        List<Employee> engineeringEmployees = service.getEmployeesByDepartment("Engineering");
        engineeringEmployees.forEach(System.out::println);
        
        // Second call should use cache
        System.out.println("\nSecond call to same department (should use cache):");
        List<Employee> engineeringEmployees2 = service.getEmployeesByDepartment("Engineering");
        System.out.println("Count: " + engineeringEmployees2.size());
        
        System.out.println("\n6. Average salary by department:");
        Map<String, Double> avgSalaries = service.getAverageSalaryByDepartment();
        avgSalaries.forEach((dept, avg) -> 
            System.out.println("  " + dept + ": $" + String.format("%.2f", avg)));
        
        System.out.println("\n7. Top paid employees:");
        List<Employee> topPaid = service.getTopPaidEmployees(3);
        topPaid.forEach(emp -> 
            System.out.println("  " + emp.getName() + ": $" + emp.getSalary()));
        
        System.out.println("\n8. Longest serving employees:");
        List<Employee> longestServing = service.getLongestServingEmployees(3);
        longestServing.forEach(emp -> 
            System.out.println("  " + emp.getName() + ": " + emp.getYearsOfService() + " years"));
        
        System.out.println("\n9. Overall average salary:");
        double avgSalary = service.calculateAverageSalary();
        System.out.println("Average salary: $" + String.format("%.2f", avgSalary));
        
        System.out.println("\n10. Deleting employee:");
        boolean deleted = service.deleteEmployee(emp4.getId());
        System.out.println("Employee deleted: " + deleted);
        eventManager.notifyEmployeeDeleted(emp4.getId());
        
        System.out.println("\nEmployees after deletion:");
        service.getAllEmployees().forEach(System.out::println);
    }
}