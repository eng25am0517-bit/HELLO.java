import java.util.Scanner;

public class SmartTrafficAnalyzer {
    public static void main(String[] args) {
        // Initialize the Scanner to read from the terminal
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Enter Vehicle Details ---");
        
        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = scanner.nextLine();
        
        System.out.print("Enter Vehicle Speed (km/h): ");
        int speed = scanner.nextInt();
        
        System.out.print("Enter Speed Limit (km/h): ");
        int speedLimit = scanner.nextInt();
        
        System.out.print("Has Seat Belt/Helmet? (true/false): ");
        boolean hasSeatBelt = scanner.nextBoolean();
        
        System.out.print("Has Valid License? (true/false): ");
        boolean hasValidLicense = scanner.nextBoolean();

        // Close the scanner as we don't need it anymore
        scanner.close();

        // Calculate speed parameters
        int excessSpeed = speed > speedLimit ? speed - speedLimit : 0;
        String speedStatus = excessSpeed > 0 ? "OVER SPEED" : "NORMAL";

        // Bitwise Violation Flags & Fine Calculation
        int violationFlags = 0;
        int totalFine = 0;

        if (excessSpeed > 0) {
            violationFlags |= 1; 
            totalFine += 1500;
        }
        if (!hasSeatBelt) {
            violationFlags |= 4;
            totalFine += 1000;
        }
        if (!hasValidLicense) {
            violationFlags |= 8;
            totalFine += 5000;
        }

        // Determine Risk Level
        String riskLevel = (excessSpeed >= 20 || violationFlags >= 5) ? "HIGH" : "LOW";

        // Generate Report
        System.out.println("\n****************************************");
        System.out.println("         SMART TRAFFIC ANALYZER         ");
        System.out.println("****************************************\n");
        
        System.out.println("Vehicle Number   : " + vehicleNumber);
        System.out.println("Speed            : " + speed + " km/h");
        System.out.println("Speed Limit      : " + speedLimit + " km/h");
        System.out.println("Excess Speed     : " + excessSpeed + " km/h\n");
        
        System.out.println("Speed Status     : " + speedStatus);
        System.out.println("Seat Belt Status : " + (hasSeatBelt ? "VALID" : "VIOLATION"));
        System.out.println("License Status   : " + (hasValidLicense ? "VALID" : "VIOLATION") + "\n");
        
        System.out.println("Total Fine       : ₹" + totalFine + "\n");
        
        System.out.println("Risk Level       : " + riskLevel + "\n");
        
        System.out.println("Violation Flags  : " + violationFlags);
        System.out.println("\n****************************************");
    }
}