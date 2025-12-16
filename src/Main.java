import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double currentBalance = 150.0; // Initial balance

        System.out.println("Welcome to the Simple Console ATM!");

        while (true) {
            // Display menu
            System.out.println("\nPlease select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            int choice = scanner.nextInt();

            // Handle menu options using switch-case
            switch (choice) {
                case 1: // Check Balance
                    System.out.printf("Your current balance is: %.2f taka\n", currentBalance);
                    break;
                case 2: // Deposit Funds
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    // Check for negative deposit amount
                    if (depositAmount <= 0) {
                        System.out.println("Error: Cannot deposit negative or zero amount!");
                    } else {
                        currentBalance += depositAmount;
                        System.out.printf("Successfully deposited %.2f taka\n", depositAmount);
                        System.out.printf("New balance: %.2f taka\n", currentBalance);
                    }
                    break;
                case 3: // Withdraw Funds
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();

                    // Check for negative withdrawal amount
                    if (withdrawAmount <= 0) {
                        System.out.println("Error: Cannot withdraw negative or zero amount!");
                    }
                    // Check if withdrawal exceeds maximum limit
                    else if (withdrawAmount > 100) {
                        System.out.println("Error: Maximum withdrawal per transaction is 100 taka!");
                    }
                    // Check for sufficient funds
                    else if (withdrawAmount > currentBalance) {
                        System.out.println("Error: Insufficient funds!");
                        System.out.printf("Your current balance is: %.2f taka\n", currentBalance);
                    } else {
                        currentBalance -= withdrawAmount;
                        System.out.printf("Successfully withdrawn %.2f taka\n", withdrawAmount);
                        System.out.printf("New balance: %.2f taka\n", currentBalance);
                    }
                    break;
                case 4: // Exit
                    System.out.println("Thank you for using the ATM! Goodbye.");
                    scanner.close();
                    return;
                default: // Handle invalid menu options
                    System.out.println("Error: Invalid option! Please select 1-4.");
                    break;
            }
        }
    }
}