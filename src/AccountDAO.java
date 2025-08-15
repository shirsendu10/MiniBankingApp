import java.sql.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AccountDAO {

    // Create new account
    public boolean createAccount(Account account) {
        String sql = "INSERT INTO accounts (account_number, holder_name, email, phone, balance, account_type, is_active) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Generate unique account number
            account.setAccountNumber(generateAccountNumber());

            stmt.setString(1, account.getAccountNumber());
            stmt.setString(2, account.getHolderName());
            stmt.setString(3, account.getEmail());
            stmt.setString(4, account.getPhone());
            stmt.setBigDecimal(5, account.getBalance());
            stmt.setString(6, account.getAccountType());
            stmt.setBoolean(7, account.isActive());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }

    // Generate unique account number
    private String generateAccountNumber() {
        Random random = new Random();
        long number = 1000000000L + random.nextLong() % 9000000000L;
        return Math.abs(number) + "";
    }

    // Get account by account number
    public Account getAccountByNumber(String accountNumber) {
        String sql = "SELECT * FROM accounts WHERE account_number = ? AND is_active = true";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, accountNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("account_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setHolderName(rs.getString("holder_name"));
                account.setEmail(rs.getString("email"));
                account.setPhone(rs.getString("phone"));
                account.setBalance(rs.getBigDecimal("balance"));
                account.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
                account.setAccountType(rs.getString("account_type"));
                account.setActive(rs.getBoolean("is_active"));
                return account;
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving account: " + e.getMessage());
        }

        return null;
    }

    // Update account balance
    public boolean updateBalance(String accountNumber, BigDecimal newBalance) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBigDecimal(1, newBalance);
            stmt.setString(2, accountNumber);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE is_active = true";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Account account = new Account();
                account.setAccountId(rs.getInt("account_id"));
                account.setAccountNumber(rs.getString("account_number"));
                account.setHolderName(rs.getString("holder_name"));
                account.setEmail(rs.getString("email"));
                account.setPhone(rs.getString("phone"));
                account.setBalance(rs.getBigDecimal("balance"));
                account.setCreatedDate(rs.getTimestamp("created_date").toLocalDateTime());
                account.setAccountType(rs.getString("account_type"));
                account.setActive(rs.getBoolean("is_active"));
                accounts.add(account);
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving accounts: " + e.getMessage());
        }

        return accounts;
    }

    // Close account
    public boolean closeAccount(String accountNumber) {
        String sql = "UPDATE accounts SET is_active = false WHERE account_number = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, accountNumber);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error closing account: " + e.getMessage());
            return false;
        }
    }
}
