public class Account {

    private String accountNumber;
    private String password;
    private double balance;

    public Account(String accountNumber, String password) {
        this.accountNumber = accountNumber;
        this.password = password;
        this.balance = 0.0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance -= amount;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void transferTo(Account receiver, double amount) {
        if (receiver == null) {
            throw new IllegalArgumentException("Receiver account cannot be null");
        }

        if (receiver == this) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }

        withdraw(amount);
        receiver.deposit(amount);
    }
}