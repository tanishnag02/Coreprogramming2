import java.util.Scanner;

public class TriangularParkRun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get user input for the three sides of the triangle (in meters)
        System.out.print("Enter the length of side 1 (in meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter the length of side 2 (in meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter the length of side 3 (in meters): ");
        double side3 = input.nextDouble();

        // Calculate perimeter of the triangle
        double perimeter = side1 + side2 + side3;

        // Total distance to be run in meters (5 km = 5000 meters)
        double totalDistance = 5000.0;

        // Calculate number of rounds (use Math.ceil to round up to next whole number)
        int rounds = (int) Math.ceil(totalDistance / perimeter);

        // Display the result
        System.out.println("The athlete must complete " + rounds + " rounds to run 5 km.");
    }
}
