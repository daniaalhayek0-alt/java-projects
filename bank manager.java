import java.util.ArrayList;
import java.util.Scanner;
public class BankManager {
    private ArrayList<BankAccount> accounts;
    private Scanner scanner;

    public BankManager() {
        accounts = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to Bank Account Manager ===");

        while (true) {
            showMainMenu();
            int choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    selectAccount();
                    break;
                case 3:
                    displayAllAccounts();
                    break;
                case 4:
                    System.out.println("Thank you for using Bank Manager!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    private void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create New Account");
        System.out.println("2. Access Existing Account");
        System.out.println("3. Display All Accounts");
        System.out.println("4. Exit");
    }

    private void createAccount() {
        System.out.println("\n=== Create New Account ===");

        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();

        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();

        double initialBalance = getDoubleInput("Enter initial deposit: $");

        BankAccount newAccount = new BankAccount(name, accNumber, initialBalance);
        accounts.add(newAccount);

        System.out.println("Account created successfully!");
        newAccount.displayAccountInfo();
    }

    private void selectAccount() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found! Please create an account first.");
            return;
        }

        System.out.print("Enter account number to access: ");
        String accNumber = scanner.nextLine();

        BankAccount account = findAccount(accNumber);
        if (account != null) {
            accountOperations(account);
        } else {
            System.out.println("Account not found!");
        }
    }

    private void accountOperations(BankAccount account) {
        while (true) {
            System.out.println("\n=== Account Operations ===");
            System.out.println("Account: " + account.getAccountHolder());
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Information");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Choose an option: ");

            switch (choice) {
                case 1:
                    double depositAmount = getDoubleInput("Enter deposit amount: $");
                    account.deposit(depositAmount);
                    break;
                case 2:
                    double withdrawAmount = getDoubleInput("Enter withdrawal amount: $");
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.displayAccountInfo();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }

        System.out.println("\n=== All Accounts ===");
        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);
            System.out.println((i + 1) + ". " + acc.getAccountHolder() +
                    " (" + acc.getAccountNumber() + ") - $" + acc.getBalance());
        }
    }

    private BankAccount findAccount(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    // Helper methods for input validation
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Clear the buffer
        return input;
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: $");
            scanner.next();
        }
        double input = scanner.nextDouble();
        scanner.nextLine(); // Clear the buffer
        return input;
    }
}
