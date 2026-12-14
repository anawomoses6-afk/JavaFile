public class BankAccount {

    private double balance;
    private String pin;

    public BankAccount() {
        balance = 0;
        pin = "1234";
    }


    public BankAccount(double balance, String pin) {
        this.balance = balance;
        this.pin = pin;
    }


    public double getBalance() {
        return balance;
    }
    public int deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }

        return (int) balance;
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }


    public boolean withdraw(double amount, String enteredPin) {
        if (enteredPin == null || !enteredPin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}