import java.util.Scanner; // Import the Scanner class

public class AddNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt(); // Read user input integer

        System.out.println("Enter second number:");
        int num2 = scanner.nextInt(); // Read another integer

        int sum = num1 + num2; // Calculate the sum

        System.out.println("The sum is: " + sum); // Print the result
        
        scanner.close(); // Close the scanner
    }
}
