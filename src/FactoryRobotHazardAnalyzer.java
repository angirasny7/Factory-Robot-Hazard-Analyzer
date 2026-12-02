
import java.util.Scanner;

/**
 * Factory Robot Hazard Analyzer
 * UC8: Fully Modular OOPs Hazard Analyzer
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

        RobotHazardAuditor auditor = new RobotHazardAuditor();

        try {
            double hazardRisk = auditor.calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        } catch (RobotSafetyException e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }
}
