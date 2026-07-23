package exceptions;

// CUSTOM EXCEPTION - extend Exception (checked) or RuntimeException (unchecked)
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class SimpleAccount {
    private double balance;

    SimpleAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Cannot withdraw " + amount + ", balance is only " + balance);
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ", remaining balance: " + balance);
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        SimpleAccount account = new SimpleAccount(500);

        try {
            account.withdraw(200);
            account.withdraw(1000); // triggers custom exception
        } catch (InsufficientBalanceException e) {
            System.out.println("Transaction failed: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt complete.");
        }
    }
}
