import  java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static BankingService bankingService = new BankingService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Mini Banking Application ===");

        while (true) {
            showMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    viewAllAccounts();
                    break;
                case 8:
                    closeAccount();
                    break;
                case 9:
                    System.out.println("Thank you for using Mini Banking Application!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Check Balance");
        System.out.println("6. View Transaction History");
        System.out.println("7. View All Accounts");
        System.out.println("8. Close Account");
        System.out.println("9. Exit");
        System.out.print("Choose an option: ");
    }

    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");

        System.out.print("Enter account holder name: ");
        String holderName = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        System.out.print("Enter initial deposit amount: $");
        BigDecimal initialDeposit = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Enter account type (SAVINGS/CURRENT): ");
        String accountType = scanner.nextLine().toUpperCase();

        if (initialDeposit.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Initial deposit must be non-negative!");
            return;
        }

        Account account = new Account("", holderName, email, phone, initialDeposit, accountType);

        if (bankingService.getAccountDAO().createAccount(account)) {
            System.out.println("Account created successfully!");
            System.out.println("Account Number: " + account.getAccountNumber());
        } else {
            System.out.println("Failed to create account.");
        }
    }

    private static void deposit() {
        System.out.println("\n--- Deposit Money ---");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter deposit amount: $");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Enter description (optional): ");
        String description = scanner.nextLine();

        bankingService.deposit(accountNumber, amount, description);
    }

    private static void withdraw() {
        System.out.println("\n--- Withdraw Money ---");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter withdrawal amount: $");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Enter description (optional): ");
        String description = scanner.nextLine();

        bankingService.withdraw(accountNumber, amount, description);
    }

    private static void transfer() {
        System.out.println("\n--- Transfer Money ---");

        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine();

        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine();

        System.out.print("Enter transfer amount: $");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();

        System.out.print("Enter description (optional): ");
        String description = scanner.nextLine();

        bankingService.transfer(fromAccount, toAccount, amount, description);
    }

    private static void checkBalance() {
        System.out.println("\n--- Check Balance ---");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        bankingService.checkBalance(accountNumber);
    }

    private static void viewTransactionHistory() {
        System.out.println("\n--- Transaction History ---");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter number of recent transactions to view (default 10): ");
        String limitStr = scanner.nextLine();
        int limit = limitStr.isEmpty() ? 10 : Integer.parseInt(limitStr);

        List<Transaction> transactions = bankingService.getTransactionDAO().getTransactionHistory(accountNumber, limit);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("\n--- Recent Transactions ---");
            for (Transaction transaction : transactions) {
                System.out.println(transaction);
                if (transaction.getDescription() != null) {
                    System.out.println("    Description: " + transaction.getDescription());
                }
                System.out.println();
            }
        }
    }

    private static void viewAllAccounts() {
        System.out.println("\n--- All Accounts ---");

        List<Account> accounts = bankingService.getAccountDAO().getAllAccounts();

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (Account account : accounts) {
                System.out.println(account);
            }
        }
    }

    private static void closeAccount() {
        System.out.println("\n--- Close Account ---");

        System.out.print("Enter account number to close: ");
        String accountNumber = scanner.nextLine();

        Account account = bankingService.getAccountDAO().getAccountByNumber(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        if (account.getBalance().compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("Cannot close account with remaining balance: $" + account.getBalance());
            System.out.println("Please withdraw all funds first.");
            return;
        }

        System.out.print("Are you sure you want to close this account? (yes/no): ");
        String confirmation = scanner.nextLine();

        if ("yes".equalsIgnoreCase(confirmation)) {
            if (bankingService.getAccountDAO().closeAccount(accountNumber)) {
                System.out.println("Account closed successfully.");
            } else {
                System.out.println("Failed to close account.");
            }
        } else {
            System.out.println("Account closure cancelled.");
        }
    }
}