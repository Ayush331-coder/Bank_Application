package Domain;

import java.sql.Timestamp;

public class Transaction {
	private int transactionId;
	private int accountNumber;
	private String type;
	private double amount;
	private Timestamp transactionDate;

	public Transaction(int transactionId, int accountNumber, String type, double amount, Timestamp transactionDate) {
		this.transactionId = transactionId;
		this.accountNumber = accountNumber;
		this.type = type;
		this.amount = amount;
		this.transactionDate = transactionDate;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	public Timestamp getTransactionDate() {
		return transactionDate;
	}
}
