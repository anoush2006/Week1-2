import java.util.Scanner;

public class WEEK12 {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read the perimeter from the user
        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        // Calculate the side length
        double side = perimeter / 4.0;

        // Display the output in the required format
        System.out.println("The length of the side of the square is " + side);

        // Close the scanner
        input.close();
    }
}