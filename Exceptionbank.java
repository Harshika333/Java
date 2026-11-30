
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new InsufficientFundsException("Amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
        System.out.println("New balance: " + balance);
    }
}

public class Exceptionbank {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {
            account.withdraw(6000);
        }
        catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
