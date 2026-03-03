import java.util.Scanner;

public class WEEK12 {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Ask for two floating point numbers
        System.out.print("Enter the first number: ");
        double number1 = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double number2 = scanner.nextDouble();

        // Perform Arithmetic Operations and assign results to variables
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        
        // Handle division (and potential division by zero)
        double division = (number2 != 0) ? (number1 / number2) : Double.NaN;

        // Final output based on your required format
        System.out.println("Addition= "+addition);
        System.out.println("Subtraction= "+subtraction); 
        System.out.println("Multiplication= "+multiplication);
        
        
        
        if (number2 != 0) {
            System.out.println("Division= "+division);
        } else {
            System.out.println("Undefined (division by zero)");
        }

        scanner.close();
    }
}

