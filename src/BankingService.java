import java.math.BigDecimal;

public class BankingService {
    private AccountDAO accountDAO;
    private TransactionDAO transactionDAO;

    public BankingService() {
        this.accountDAO = new AccountDAO();
        this.transactionDAO = new TransactionDAO();
    }

    // Deposit money
    public boolean deposit(String accountNumber, BigDecimal amount, String description) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return false;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be positive!");
            return false;
        }

        BigDecimal newBalance = account.getBalance().add(amount);

        if (accountDAO.updateBalance(accountNumber, newBalance)) {
            Transaction transaction = new Transaction(accountNumber, "DEPOSIT", amount, newBalance, description);
            transactionDAO.recordTransaction(transaction);
            System.out.println("Deposit successful! New balance: $" + newBalance);
            return true;
        }

        return false;
    }

    // Withdraw money
    public boolean withdraw(String accountNumber, BigDecimal amount, String description) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return false;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be positive!");
            return false;
        }

        if (account.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient funds!");
            return false;
        }

        BigDecimal newBalance = account.getBalance().subtract(amount);

        if (accountDAO.updateBalance(accountNumber, newBalance)) {
            Transaction transaction = new Transaction(accountNumber, "WITHDRAW", amount, newBalance, description);
            transactionDAO.recordTransaction(transaction);
            System.out.println("Withdrawal successful! New balance: $" + newBalance);
            return true;
        }

        return false;
    }

    // Transfer money
    public boolean transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String description) {
        Account fromAccount = accountDAO.getAccountByNumber(fromAccountNumber);
        Account toAccount = accountDAO.getAccountByNumber(toAccountNumber);

        if (fromAccount == null) {
            System.out.println("Source account not found!");
            return false;
        }

        if (toAccount == null) {
            System.out.println("Destination account not found!");
            return false;
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be positive!");
            return false;
        }

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            System.out.println("Insufficient funds!");
            return false;
        }

        // Update balances
        BigDecimal newFromBalance = fromAccount.getBalance().subtract(amount);
        BigDecimal newToBalance = toAccount.getBalance().add(amount);

        if (accountDAO.updateBalance(fromAccountNumber, newFromBalance) &&
                accountDAO.updateBalance(toAccountNumber, newToBalance)) {

            // Record transactions for both accounts
            Transaction fromTransaction = new Transaction(fromAccountNumber, "TRANSFER", amount.negate(), newFromBalance, "Transfer to " + toAccountNumber + ": " + description);
            fromTransaction.setToAccountNumber(toAccountNumber);

            Transaction toTransaction = new Transaction(toAccountNumber, "TRANSFER", amount, newToBalance, "Transfer from " + fromAccountNumber + ": " + description);

            transactionDAO.recordTransaction(fromTransaction);
            transactionDAO.recordTransaction(toTransaction);

            System.out.println("Transfer successful!");
            System.out.println("From account balance: $" + newFromBalance);
            System.out.println("To account balance: $" + newToBalance);
            return true;
        }

        return false;
    }

    // Check balance
    public void checkBalance(String accountNumber) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account != null) {
            System.out.println("Account: " + account.getAccountNumber());
            System.out.println("Holder: " + account.getHolderName());
            System.out.println("Balance: $" + account.getBalance());
            System.out.println("Type: " + account.getAccountType());
        } else {
            System.out.println("Account not found!");
        }
    }

    public AccountDAO getAccountDAO() { return accountDAO; }
    public TransactionDAO getTransactionDAO() { return transactionDAO; }
}