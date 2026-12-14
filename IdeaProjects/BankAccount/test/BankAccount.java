public class BankAccount {

    private double balance;
    private String pin;


    public BankAccount() {
        this.balance = 0.0;
        this.pin = null;
    }


    public BankAccount(double initialBalance, String pin) {
        this.balance = initialBalance > 0 ? initialBalance : 0.0;
        this.pin = pin;
    }

    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }


    public boolean withdraw(double amount, String enteredPin) {
        if (enteredPin == null || this.pin == null || !this.pin.equals(enteredPin)) {
            return false;
        }

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }

        return false;
    }
}