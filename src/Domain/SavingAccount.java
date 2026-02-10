package Domain;

public class SavingAccount extends Account {
	private double interestRate;

	public SavingAccount(int accountNumber, int customerId, double balance, double interestRate) {
		super(accountNumber, customerId, balance);
		this.interestRate = interestRate;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
}
