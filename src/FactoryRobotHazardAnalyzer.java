import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer
 * UC1: Display Static Hazard Message
 * UC2: Accept Robot Hazard Inputs
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        // Display the application name
        System.out.println("Factory Robot Hazard Analyzer");

        Scanner scanner = new Scanner(System.in);

        // Accept arm precision
        System.out.println("Enter Arm Precision:");
        double armPrecision = scanner.nextDouble();

        // Accept worker density
        System.out.println("Enter Worker Density:");
        int workerDensity = scanner.nextInt();

        // Accept machinery state
        System.out.println("Enter Machinery State:");
        scanner.nextLine(); // Consume the leftover newline
        String machineryState = scanner.nextLine();

        // Display the entered inputs
        System.out.println("Arm Precision: " + armPrecision);
        System.out.println("Worker Density: " + workerDensity);
        System.out.println("Machinery State: " + machineryState);
    }
}
