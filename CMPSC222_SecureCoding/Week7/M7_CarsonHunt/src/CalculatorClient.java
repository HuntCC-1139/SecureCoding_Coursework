import javax.net.ssl.*;
import java.io.*;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            // Load truststore to verify server's certificate
            System.setProperty("javax.net.ssl.trustStore", "C:\\Users\\Carson\\OneDrive\\Desktop\\Carson\\cacerts.store");
            System.setProperty("javax.net.ssl.trustStorePassword", "changeit");

            // shows SSL handshake details for debugging
            System.setProperty("javax.net.debug", "ssl");



            // Creates an SSL socket and connects to the server
            SSLSocketFactory sslSocketFactory =
                    (SSLSocketFactory) SSLSocketFactory.getDefault();
            SSLSocket sslSocket =
                    (SSLSocket) sslSocketFactory.createSocket("localhost", 9999);



            // Set up input and output streams for communication with the server
            BufferedReader inFromUser =
                    new BufferedReader(new InputStreamReader(System.in));
            BufferedReader inFromServer =
                    new BufferedReader(new InputStreamReader(sslSocket.getInputStream()));
            BufferedWriter outToServer =
                    new BufferedWriter(new OutputStreamWriter(sslSocket.getOutputStream()));


            //Loops the program until the user chooses to exit
            while (true) {

                // Display menu options
                System.out.println("\n1) Addition");
                System.out.println("2) Subtraction");
                System.out.println("3) Division");
                System.out.println("4) Multiplication");
                System.out.println("5) Exit");
                System.out.print("\nChoice: ");

               // Read menu choice as a string
                String choiceStr = inFromUser.readLine();

                int choice;
                try {
                     // Convert menu choice to integer
                    choice = Integer.parseInt(choiceStr);
                } catch (Exception e) {
                    // check for invalid input (letters, symbols, blank)
                    System.out.println("Invalid choice.");
                    continue;
                }

                //  Reject menu choices outside 1â€“5
                if (choice < 1 || choice > 5) {
                    System.out.println("Invalid choice.");
                    continue;
                }

                // Exit option
                if (choice == 5) {
                    outToServer.write("5,0,0");
                    outToServer.newLine();
                    outToServer.flush();
                    System.out.println("Exiting...");
                    break;
                }

                // Get first number from user
                System.out.print("Enter First Number: ");
                String firstStr = inFromUser.readLine();

                //   Reject blank input
                if (firstStr == null || firstStr.trim().isEmpty()) {
                    System.out.println("Invalid number.");
                    continue;
                }

                //Get second number from user
                System.out.print("Enter Second Number: ");
                String secondStr = inFromUser.readLine();

                //   Reject blank input
                if (secondStr == null || secondStr.trim().isEmpty()) {
                    System.out.println("Invalid number.");
                    continue;
                }

                double firstValue;
                double secondValue;

                try {
                    // Convert both inputs to numbers
                    firstValue = Double.parseDouble(firstStr);
                    secondValue = Double.parseDouble(secondStr);
                } catch (Exception e) {
                    // handles letters, symbols, and other invalid formats
                    System.out.println("Invalid number.");
                    continue;
                }

                //  Prevent division by zero BEFORE sending to server
                if (choice == 3 && secondValue == 0) {
                    System.out.println("Cannot divide by zero.");
                    continue;
                }

                outToServer.write(choice + "," + firstValue + "," + secondValue);
                outToServer.newLine();
                outToServer.flush();

                // Read and display response from server
                String response = inFromServer.readLine();

                if (response.startsWith("RESULT:")) {
                    System.out.println("Result = " + response.substring(7));
                } else {
                    // Error message from server
                    System.out.println(response);
                }
            }

            // Close up resources
            inFromUser.close();
            inFromServer.close();
            outToServer.close();
            sslSocket.close();

        } catch (Exception e) {
            // Prevent System error details from being exposed to the user
            System.out.println("Client error occurred.");
        }
    }
}
