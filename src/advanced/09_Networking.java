/**
 * Networking in Java
 * 
 * This example demonstrates networking in Java:
 * 1. TCP client-server communication
 * 2. UDP client-server communication
 * 3. URL handling and HTTP requests
 * 4. Socket programming
 * 5. Multi-threaded server
 */
import java.io.*;
import java.net.*;
import java.util.concurrent.*;

// TCP Server
class TCPServer {
    private ServerSocket serverSocket;
    
    public void start(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("TCP Server started on port " + port);
        
        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());
            
            // Handle each client in a separate thread
            new ClientHandler(clientSocket).start();
        }
    }
    
    public void stop() throws IOException {
        if (serverSocket != null) {
            serverSocket.close();
        }
    }
    
    // Client handler thread
    private static class ClientHandler extends Thread {
        private Socket clientSocket;
        private PrintWriter out;
        private BufferedReader in;
        
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        public void run() {
            try {
                out = new PrintWriter(clientSocket.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    System.out.println("Received from client: " + inputLine);
                    
                    if ("bye".equals(inputLine)) {
                        out.println("Goodbye!");
                        break;
                    }
                    
                    // Echo the message back to client
                    out.println("Echo: " + inputLine);
                }
                
                in.close();
                out.close();
                clientSocket.close();
                System.out.println("Client disconnected: " + clientSocket.getInetAddress());
                
            } catch (IOException e) {
                System.out.println("Error handling client: " + e.getMessage());
            }
        }
    }
}

// TCP Client
class TCPClient {
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;
    
    public void startConnection(String ip, int port) throws IOException {
        clientSocket = new Socket(ip, port);
        out = new PrintWriter(clientSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        System.out.println("Connected to server at " + ip + ":" + port);
    }
    
    public String sendMessage(String msg) throws IOException {
        out.println(msg);
        return in.readLine();
    }
    
    public void stopConnection() throws IOException {
        in.close();
        out.close();
        clientSocket.close();
    }
}

// UDP Server
class UDPServer {
    private DatagramSocket socket;
    private byte[] buffer = new byte[256];
    
    public void start(int port) throws IOException {
        socket = new DatagramSocket(port);
        System.out.println("UDP Server started on port " + port);
        
        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            
            InetAddress address = packet.getAddress();
            int portReceived = packet.getPort();
            String received = new String(packet.getData(), 0, packet.getLength());
            
            System.out.println("UDP Server received: " + received);
            
            // Send response back to client
            String response = "UDP Echo: " + received;
            byte[] responseData = response.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(
                responseData, responseData.length, address, portReceived);
            socket.send(responsePacket);
        }
    }
}

// UDP Client
class UDPClient {
    private DatagramSocket socket;
    private InetAddress address;
    private int port;
    
    public void startConnection(String hostname, int port) throws IOException {
        socket = new DatagramSocket();
        address = InetAddress.getByName(hostname);
        this.port = port;
        System.out.println("UDP Client connected to " + hostname + ":" + port);
    }
    
    public String sendMessage(String msg) throws IOException {
        byte[] buffer = msg.getBytes();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
        socket.send(packet);
        
        byte[] responseBuffer = new byte[256];
        DatagramPacket responsePacket = new DatagramPacket(responseBuffer, responseBuffer.length);
        socket.receive(responsePacket);
        
        return new String(responsePacket.getData(), 0, responsePacket.getLength());
    }
    
    public void stopConnection() {
        socket.close();
    }
}

// Multi-threaded Server
class MultiThreadedServer {
    private ServerSocket serverSocket;
    private ExecutorService threadPool;
    
    public MultiThreadedServer() {
        threadPool = Executors.newFixedThreadPool(10); // Pool of 10 threads
    }
    
    public void start(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        System.out.println("Multi-threaded Server started on port " + port);
        
        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());
            
            // Submit client handling task to thread pool
            threadPool.submit(new ClientTask(clientSocket));
        }
    }
    
    public void stop() throws IOException {
        if (serverSocket != null) {
            serverSocket.close();
        }
        threadPool.shutdown();
    }
    
    // Client handling task
    private static class ClientTask implements Runnable {
        private Socket clientSocket;
        
        public ClientTask(Socket socket) {
            this.clientSocket = socket;
        }
        
        @Override
        public void run() {
            try {
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                
                out.println("Welcome to Multi-threaded Server! Thread: " + 
                           Thread.currentThread().getName());
                
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    System.out.println("Received from " + clientSocket.getInetAddress() + 
                                     ": " + inputLine);
                    
                    if ("bye".equals(inputLine)) {
                        out.println("Goodbye from thread " + Thread.currentThread().getName());
                        break;
                    }
                    
                    out.println("Processed by " + Thread.currentThread().getName() + 
                               ": " + inputLine.toUpperCase());
                }
                
                in.close();
                out.close();
                clientSocket.close();
                System.out.println("Client disconnected: " + clientSocket.getInetAddress());
                
            } catch (IOException e) {
                System.out.println("Error handling client: " + e.getMessage());
            }
        }
    }
}

public class NetworkingExample {
    public static void main(String[] args) {
        System.out.println("Networking in Java:");
        
        // Note: For demonstration purposes, we'll show the code structure
        // Actual execution would require running server and client separately
        
        System.out.println("\n1. TCP Client-Server Example:");
        System.out.println("Server code: TCPServer class");
        System.out.println("Client code: TCPClient class");
        System.out.println("To test: Run server in one terminal, client in another");
        
        System.out.println("\n2. UDP Client-Server Example:");
        System.out.println("Server code: UDPServer class");
        System.out.println("Client code: UDPClient class");
        
        System.out.println("\n3. Multi-threaded Server Example:");
        System.out.println("Server code: MultiThreadedServer class");
        System.out.println("Can handle multiple clients concurrently");
        
        System.out.println("\n4. URL Handling Example:");
        urlHandlingExample();
        
        System.out.println("\nNote: To run networking examples:");
        System.out.println("1. Compile all classes: javac *.java");
        System.out.println("2. Run server: java TCPServer (or UDPServer, MultiThreadedServer)");
        System.out.println("3. Run client: java TCPClient (or UDPClient)");
    }
    
    public static void urlHandlingExample() {
        try {
            System.out.println("\nURL Handling:");
            URL url = new URL("https://httpbin.org/get");
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getPort());
            System.out.println("Path: " + url.getPath());
            
            // Simple HTTP GET request (for demonstration only)
            System.out.println("\nNote: For HTTP requests, consider using:");
            System.out.println("- java.net.HttpURLConnection (built-in)");
            System.out.println("- Apache HttpClient library");
            System.out.println("- OkHttp library");
            
        } catch (MalformedURLException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}