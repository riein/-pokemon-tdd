package Bank;

public class Account {

    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void addAmount(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}