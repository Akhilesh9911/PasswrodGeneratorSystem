package src.com.week1;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    String password = PasswordGenerator.generatePassword(8);
                    System.out.println("Generated Password: " + password);
                    break;

                case 2:
                    System.out.print("Enter password to check: ");
                    String input = scanner.nextLine();
                    String result = PasswordStrengthChecker.checkStrength(input);
                    System.out.println("Password Strength: " + result);
                    break;

                case 3:
                    printUsefulInformation();
                    break;


                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void printUsefulInformation() {
    System.out.println("\n=== Password Safety Guidelines ===");
    System.out.println("• Use a minimum password length of 8 characters.");
    System.out.println("• Include uppercase and lowercase letters.");
    System.out.println("• Include numbers and special characters.");
    System.out.println("• Avoid using common words or personal information.");
    System.out.println("• Do not reuse passwords across multiple accounts.");
    System.out.println("• Generate passwords randomly whenever possible.");
}


    private static void printMenu() {
        System.out.println("\n==== Password Generator ====");
        System.out.println("1. Generate Password");
        System.out.println("2. Check Password Strength");
        System.out.println("3. Useful Information");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
}
