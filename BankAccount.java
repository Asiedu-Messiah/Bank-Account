public class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private String accountType;
    private boolean isActive;

    public BankAccount(String accountNumber, String accountHolder, double balance, String accountType, boolean isActive) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = isActive;
    }

    public boolean deposit(double amount) {
        if (!isActive || amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (!isActive || amount <= 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean closeAccount() {
        if (balance == 0) {
            isActive = false;
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return isActive;
    }
}
