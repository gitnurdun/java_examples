/**
 * JDBC (Java Database Connectivity) Example
 * 
 * This example demonstrates JDBC in Java:
 * 1. Connecting to a database
 * 2. Executing SQL queries
 * 3. PreparedStatement for parameterized queries
 * 4. Transactions
 * 5. Connection pooling concepts
 * 
 * Note: This example uses H2 in-memory database for demonstration.
 * For real applications, you would use MySQL, PostgreSQL, etc.
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBCExample {
    // Database URL for H2 in-memory database
    private static final String DB_URL = "jdbc:h2:mem:testdb";
    private static final String USER = "sa";
    private static final String PASS = "";
    
    public static void main(String[] args) {
        System.out.println("JDBC Example:");
        
        try {
            // Load H2 JDBC driver
            Class.forName("org.h2.Driver");
            
            // Connect to database
            System.out.println("\n1. Connecting to database:");
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            System.out.println("Connected to database successfully!");
            
            // Create table
            System.out.println("\n2. Creating table:");
            createTable(conn);
            
            // Insert data
            System.out.println("\n3. Inserting data:");
            insertData(conn);
            
            // Query data
            System.out.println("\n4. Querying data:");
            queryData(conn);
            
            // Update data
            System.out.println("\n5. Updating data:");
            updateData(conn);
            
            // Delete data
            System.out.println("\n6. Deleting data:");
            deleteData(conn);
            
            // Using PreparedStatement
            System.out.println("\n7. Using PreparedStatement:");
            usePreparedStatement(conn);
            
            // Transactions
            System.out.println("\n8. Transactions:");
            demonstrateTransactions(conn);
            
            // Close connection
            conn.close();
            System.out.println("\nDatabase connection closed.");
            
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Create table
    public static void createTable(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS employees (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
                     "name VARCHAR(100) NOT NULL, " +
                     "age INT, " +
                     "department VARCHAR(50), " +
                     "salary DECIMAL(10, 2))";
        
        Statement stmt = conn.createStatement();
        stmt.execute(sql);
        System.out.println("Table 'employees' created successfully!");
        stmt.close();
    }
    
    // Insert data
    public static void insertData(Connection conn) throws SQLException {
        String sql = "INSERT INTO employees (name, age, department, salary) VALUES " +
                     "('Alice Johnson', 30, 'Engineering', 75000.00), " +
                     "('Bob Smith', 35, 'Marketing', 65000.00), " +
                     "('Charlie Brown', 28, 'Engineering', 70000.00), " +
                     "('Diana Prince', 32, 'HR', 60000.00)";
        
        Statement stmt = conn.createStatement();
        int rowsAffected = stmt.executeUpdate(sql);
        System.out.println(rowsAffected + " rows inserted!");
        stmt.close();
    }
    
    // Query data
    public static void queryData(Connection conn) throws SQLException {
        String sql = "SELECT * FROM employees";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        System.out.println("Employee Data:");
        System.out.println("ID | Name           | Age | Department  | Salary");
        System.out.println("---|----------------|-----|-------------|----------");
        
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            String department = rs.getString("department");
            double salary = rs.getDouble("salary");
            
            System.out.printf("%2d | %-14s | %3d | %-11s | %.2f%n", 
                            id, name, age, department, salary);
        }
        
        rs.close();
        stmt.close();
    }
    
    // Update data
    public static void updateData(Connection conn) throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE department = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setDouble(1, 80000.00);  // New salary
        pstmt.setString(2, "Engineering");  // Department
        
        int rowsAffected = pstmt.executeUpdate();
        System.out.println(rowsAffected + " rows updated!");
        pstmt.close();
    }
    
    // Delete data
    public static void deleteData(Connection conn) throws SQLException {
        String sql = "DELETE FROM employees WHERE age < ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, 30);  // Age threshold
        
        int rowsAffected = pstmt.executeUpdate();
        System.out.println(rowsAffected + " rows deleted!");
        pstmt.close();
    }
    
    // Using PreparedStatement for parameterized queries
    public static void usePreparedStatement(Connection conn) throws SQLException {
        String sql = "SELECT * FROM employees WHERE department = ? AND salary > ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, "Engineering");
        pstmt.setDouble(2, 60000.00);
        
        ResultSet rs = pstmt.executeQuery();
        System.out.println("Engineering employees with salary > 60000:");
        
        while (rs.next()) {
            System.out.println("  " + rs.getString("name") + 
                             " - Salary: " + rs.getDouble("salary"));
        }
        
        rs.close();
        pstmt.close();
    }
    
    // Demonstrate transactions
    public static void demonstrateTransactions(Connection conn) throws SQLException {
        // Disable auto-commit to start transaction
        conn.setAutoCommit(false);
        
        try {
            // First operation
            String sql1 = "INSERT INTO employees (name, age, department, salary) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt1 = conn.prepareStatement(sql1);
            pstmt1.setString(1, "Transaction User");
            pstmt1.setInt(2, 25);
            pstmt1.setString(3, "Finance");
            pstmt1.setDouble(4, 55000.00);
            pstmt1.executeUpdate();
            pstmt1.close();
            
            // Second operation
            String sql2 = "UPDATE employees SET salary = salary + ? WHERE department = ?";
            PreparedStatement pstmt2 = conn.prepareStatement(sql2);
            pstmt2.setDouble(1, 5000.00);
            pstmt2.setString(2, "Finance");
            pstmt2.executeUpdate();
            pstmt2.close();
            
            // Commit transaction
            conn.commit();
            System.out.println("Transaction committed successfully!");
            
        } catch (SQLException e) {
            // Rollback transaction on error
            conn.rollback();
            System.out.println("Transaction rolled back due to error: " + e.getMessage());
            throw e;
        } finally {
            // Re-enable auto-commit
            conn.setAutoCommit(true);
        }
    }
}