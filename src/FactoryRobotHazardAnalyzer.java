
import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer
 * UC1: Display Static Hazard Message
 * UC2: Accept Robot Hazard Inputs
 * UC3: Calculate Hazard Risk Score
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        // Display the application name
        System.out.println("Factory Robot Hazard Analyzer");

        Scanner scanner = new Scanner(System.in);

        // Accept robot hazard inputs
        System.out.println("Enter Arm Precision:");
        double armPrecision = scanner.nextDouble();

        System.out.println("Enter Worker Density:");
        int workerDensity = scanner.nextInt();

        System.out.println("Enter Machinery State:");
        scanner.nextLine();
        String machineryState = scanner.nextLine();

        // Determine machine risk factor
        double machineRiskFactor = 0.0;

        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else if (machineryState.equals("Critical")) {
            machineRiskFactor = 3.0;
        }

        // Calculate hazard risk score
        double hazardRisk = ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);

        // Display the calculated risk score
        System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        scanner.close();
    }
}
