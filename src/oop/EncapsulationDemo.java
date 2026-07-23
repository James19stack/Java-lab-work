package oop;

// ENCAPSULATION
// Fields are private (hidden from outside access) and only reachable
// through public getters/setters, which can enforce rules/validation.
class BankAccount {
    private String owner;
    private double balance; // hidden - can't be touched directly from outside

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
    }

    public String getOwner() {
        return owner;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("James", 1000.0);

        // account.balance = 100000;  // NOT ALLOWED - private field
        account.deposit(500);
        account.withdraw(200);
        account.withdraw(999999); // triggers validation message

        System.out.println(account.getOwner() + "'s balance: " + account.getBalance());
    }
}
