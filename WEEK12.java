import java.util.Scanner;

public class WEEK12 {
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter temperature in Celsius: ");

        // Read the Celsius temperature as a double
        double celsius = scanner.nextDouble();

        // Close the scanner
        scanner.close();

        // Apply the conversion formula: (celsius * 9/5) + 32
        // We use 9.0/5 to ensure floating-point division
        double fahrenheit = (celsius * 9.0/5.0) + 32;

        // Print the result with the specified output format
        System.out.printf("%.2f celsius is %.2f fahrenheit\n", celsius, fahrenheit);
    }
}

