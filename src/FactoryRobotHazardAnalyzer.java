
import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer
 * UC1: Display Static Hazard Message
 * UC2: Accept Robot Hazard Inputs
 * UC3: Calculate Hazard Risk Score
 * UC4: Introduce Input Validation
 * UC5: Refactor Validation into Separate Method
 */
public class FactoryRobotHazardAnalyzer {

    public static void main(String[] args) {

        System.out.println("Factory Robot Hazard Analyzer");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Arm Precision:");
        double armPrecision = scanner.nextDouble();

        System.out.println("Enter Worker Density:");
        int workerDensity = scanner.nextInt();

        System.out.println("Enter Machinery State:");
        scanner.nextLine();
        String machineryState = scanner.nextLine();

        double hazardRisk = calculateHazardRisk(
                armPrecision, workerDensity, machineryState);

        if (hazardRisk != -1.0) {
            System.out.println("Robot Hazard Risk Score: " + hazardRisk);
        }

        scanner.close();
    }

    public static double calculateHazardRisk(
            double armPrecision, int workerDensity, String machineryState) {

        if (armPrecision < 0.0 || armPrecision > 1.0) {
            System.out.println("Error: Arm precision must be 0.0-1.0");
            return -1.0;
        } else if (workerDensity < 1 || workerDensity > 20) {
            System.out.println("Error: Worker density must be 1-20");
            return -1.0;
        } else if (!machineryState.equals("Worn")
                && !machineryState.equals("Faulty")
                && !machineryState.equals("Critical")) {
            System.out.println("Error: Unsupported machinery state");
            return -1.0;
        }

        double machineRiskFactor = 0.0;

        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else if (machineryState.equals("Critical")) {
            machineRiskFactor = 3.0;
        }

        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }
}
