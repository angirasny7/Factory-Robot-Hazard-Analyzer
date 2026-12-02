
import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer
 * UC1: Display Static Hazard Message
 * UC2: Accept Robot Hazard Inputs
 * UC3: Calculate Hazard Risk Score
 * UC4: Introduce Input Validation
 * UC5: Refactor Validation into Separate Method
 * UC6: Introduce Custom Exception
 * UC7: Machinery State Risk Mapping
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

        try {
            double hazardRisk = calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        } catch (RobotSafetyException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }

    public static double calculateHazardRisk(
            double armPrecision, int workerDensity, String machineryState)
            throws RobotSafetyException {

        if (armPrecision < 0.0 || armPrecision > 1.0) {
            throw new RobotSafetyException(
                    "Error: Arm precision must be 0.0-1.0");
        }

        if (workerDensity < 1 || workerDensity > 20) {
            throw new RobotSafetyException(
                    "Error: Worker density must be 1-20");
        }

        double machineRiskFactor = getMachineRiskFactor(machineryState);

        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }

    public static double getMachineRiskFactor(String machineryState)
            throws RobotSafetyException {

        if (machineryState.equals("Worn")) {
            return 1.3;
        } else if (machineryState.equals("Faulty")) {
            return 2.0;
        } else if (machineryState.equals("Critical")) {
            return 3.0;
        } else {
            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }
    }
}
