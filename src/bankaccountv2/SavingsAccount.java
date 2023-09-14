package bankaccountv2;

public class SavingsAccount extends BankAccount {
    // Interest rate stored as a decimal (e.g., 1% stored as 0.01)
    private double interestRate;

    public SavingsAccount(int accountNumber, String owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);

        if (interestRate < 0 || interestRate > 0.1) {
            // No "this." here as we want the argument variable
            System.err.printf("Interest rate %.3f must be between 0 and 0.1\n", interestRate);
        } else {
            // Duplicate variable name, so "this." needed
            this.interestRate = interestRate;
        }
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void earnInterest() {
        // When interest is compounded monthly, you get 1/12th the interest every month.
        deposit(getBalance() * interestRate / 12);
    }

    public String toString() {
        String result;
        result = super.toString() + String.format("  Interest: %.1f%%", interestRate * 100);
        return result;
    }
}
