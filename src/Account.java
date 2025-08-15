import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private int accountId;
    private String accountNumber;
    private String holderName;
    private String email;
    private String phone;
    private BigDecimal balance;
    private LocalDateTime createdDate;
    private String accountType; // SAVINGS, CURRENT
    private boolean isActive;

    // Constructors
    public Account() {}

    public Account(String accountNumber, String holderName, String email, String phone,
                   BigDecimal balance, String accountType) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.email = email;
        this.phone = phone;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = true;
    }

    // Getters and Setters
    public int getAccountId() { return accountId; }
    public void setAccountId(int accountId) { this.accountId = accountId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    @Override
    public String toString() {
        return String.format("Account{ID=%d, Number='%s', Holder='%s', Balance=%.2f, Type='%s', Active=%s}",
                accountId, accountNumber, holderName, balance, accountType, isActive);
    }
}
