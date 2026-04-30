package project;
import java.util.Scanner;

public class EngineeringTool {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        boolean continueProgram = true;

        System.out.println("=== Engineering Tool v1.0 ===");

        do {
            System.out.println("1. Calculate Circle Area");
            System.out.println("2. Calculate Power");
            System.out.println("3. Validate Project Code & Exit");

            System.out.print("Choose: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("\nEnter radius: ");
                double radius = scanner.nextDouble();
                double area = Math.PI * Math.pow(radius, 2);
                System.out.println("Area: " + area);
                System.out.println("Rounded Area (Ceil): " + Math.ceil(area));
            } 
            else if (choice == 2) {
                System.out.print("\nEnter base number: ");
                double base = scanner.nextDouble();
                System.out.print("Enter exponent: ");
                double exponent = scanner.nextDouble();
                System.out.println("Result: " + Math.pow(base, exponent));
            } 
            else if (choice == 3) {
                validateCode(scanner);
                printBanner();
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }

            System.out.print("\nWould you like to continue? (true/false): ");
            continueProgram = scanner.nextBoolean();

            if (!continueProgram && choice != 3) {
                printBanner();
            }

            System.out.println();

        } while (continueProgram);

        scanner.close();
    }

    public static void validateCode(Scanner scanner) {
        scanner.nextLine(); 
        System.out.print("\nEnter Secret Project Code: ");
        String code = scanner.nextLine();
        String cleanCode = code.trim().toUpperCase();

        System.out.println("\n--- Final Validation Report ---");
        System.out.println("Clean Code: " + cleanCode);
        System.out.println("Code Length: " + cleanCode.length());
        System.out.println("Contains 'PRO': " + cleanCode.contains("PRO"));
        System.out.println("Is Empty: " + cleanCode.isEmpty());
    }

    public static void printBanner() {
        System.out.println("\n******************************");
        System.out.println("   THANK YOU FOR USING TOOL");
        System.out.println("******************************");
    }
}
