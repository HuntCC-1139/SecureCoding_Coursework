import javax.net.ssl.*;
import java.io.*;

public class CalculatorServer implements CalculatorService{
    
    // Basic calculator operations for CalculatorService interface. 

@Override
    public double add(double a, double b) { return a + b; }

    @Override
    public double sub(double a, double b) { return a - b; }

    @Override
    public double div(double a, double b) { return a / b; }

    @Override
    public double mul(double a, double b) { return a * b; }

    public static void main(String[] args) {
        try {
            // Load keystore
            // SSL Configuration
            // Load the servers keystone so it can authenticate itself to clients during the SSL handshake.
            System.setProperty("javax.net.ssl.keyStore", "C:\\Users\\Carson\\OneDrive\\Desktop\\Carson\\server.store");
            System.setProperty("javax.net.ssl.keyStorePassword", "123456");

            // shows SSL handshake details
            System.setProperty("javax.net.debug", "ssl");

            // Create SSL server socket
            // Listens securely om port 9999 for incoming connections. 
            SSLServerSocketFactory sslServerSocketFactory =
                    (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
            SSLServerSocket sslServerSocket =
                    (SSLServerSocket) sslServerSocketFactory.createServerSocket(9999);

            System.out.println("Secure Calculator Server running on port 9999...");

            // Accept a secure client connection
            SSLSocket sslSocket = (SSLSocket) sslServerSocket.accept();

            // Set up input and output streams for communication with the client
            BufferedReader inFromClient =
                    new BufferedReader(new InputStreamReader(sslSocket.getInputStream()));
            BufferedWriter outToClient =
                    new BufferedWriter(new OutputStreamWriter(sslSocket.getOutputStream()));

            CalculatorServer calc = new CalculatorServer();

            String request;

            // Maain server loop
            // Processes client requests until EXIT command is sent from client or connection is closed.
            while ((request = inFromClient.readLine()) != null) {

                try {
                    // Split incoming request into the format: choice,a,b
                    String[] parts = request.split(",");

                    int choice = Integer.parseInt(parts[0]);

                    // Handle exit request
                    if (choice == 5) {
                        outToClient.write("EXIT");
                        outToClient.newLine();
                        outToClient.flush();
                        break;
                    }

                    // Parse numeric values 
                    double a = Double.parseDouble(parts[1]);
                    double b = Double.parseDouble(parts[2]);

                    double result = 0;

                    // Includes server-side validation to prevent invalid operations and division by zero. Also returns safe error messages instead of system errors or stack traces.
                    switch (choice) {
                        case 1: result = calc.add(a, b); break;
                        case 2: result = calc.sub(a, b); break;
                        case 3:
                            // Prevent division by zero 
                            if (b == 0) {
                                outToClient.write("ERROR: Cannot divide by zero");
                                outToClient.newLine();
                                outToClient.flush();
                                continue;
                            }
                         if (choice == 3 && b == 0) {
                            outToClient.write("ERROR: Cannot divide by zero");
                            outToClient.newLine();
                            outToClient.flush();
                            continue;
                        }
                            break;
                        case 4: result = calc.mul(a, b); break;
                        default:
                            // Invalid operation choice 
                            outToClient.write("ERROR: Invalid operation");
                            outToClient.newLine();
                            outToClient.flush();
                            continue;
                    }

                    // Send result back to client
                    outToClient.write("RESULT:" + result);
                    outToClient.newLine();
                    outToClient.flush();

                } catch (Exception e) {
                    // Error handling to not send system errors or stack traces to the user, instead return a safe error message
                    outToClient.write("ERROR: Invalid input");
                    outToClient.newLine();
                    outToClient.flush();
                }
            }

            // cleaning up resources
            inFromClient.close();
            outToClient.close();
            sslSocket.close();
            sslServerSocket.close();

        // Prevent System error details from being exposed to the user
        } catch (Exception e) {
            System.out.println("Server error occurred.");
        }
    }
}
