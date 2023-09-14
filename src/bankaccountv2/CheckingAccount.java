package bankaccountv2;

public class CheckingAccount extends BankAccount {

	public CheckingAccount(int accountNumber, String owner, double balance) {
		super(accountNumber, owner, balance);
	}

	public void deposit(double amount) {
		if (amount < 0) {
			System.err.printf("Deposit $%.2f may not be negative\n", amount);
		} else {
			balance = balance + amount;
		}
	}

	public void withdraw(double amount) {
		if (amount < 0) {
			System.err.printf("Withdrawal $%.2f may not be negative\n", amount);
		} else if (amount > balance) {
			System.err.printf("Withdrawal $%.2f exceeds balance $%.2f\n", amount, balance);
		} else {
			System.out.println(balance);
			balance = balance - amount;
			System.out.println(balance);
		}
	}

	public void writeCheck(String payee, double amount) {
		withdraw(amount);
		System.out.printf("Pay to %s $%.2f\n", payee, amount);
	}

	@Override
	public String toString() {
		String result;
		// result = String.format("Account: %d Owner: %s Balance: $%.2f", accountNumber,
		// owner, balance);
		result = super.toString();
		return result;
	}
}
