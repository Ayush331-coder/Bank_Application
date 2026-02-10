package BankApplication;

import Services.BankService;
import Services.TransactionService;
import Services.AuthService;
import java.util.Scanner;

public class BankApplication {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		AuthService auth = new AuthService();
		BankService bank = new BankService();
		TransactionService txService = new TransactionService();

		System.out.println("===== BANK LOGIN =====");
		System.out.print("Customer ID: ");
		int custId = sc.nextInt();
		sc.nextLine();
		System.out.print("Password: ");
		String password = sc.nextLine();

		if (!auth.login(custId, password)) {
			System.out.println("Login Failed! Invalid Customer ID or Password.");
			sc.close();
			return;
		}

		System.out.println("Login Successful! Welcome Customer " + custId);

		int choice;
		do {
			System.out.println("\n===== BANK MENU =====");
			System.out.println("1. Create Account");
			System.out.println("2. View Account");
			System.out.println("3. Deposit");
			System.out.println("4. Withdraw");
			System.out.println("5. Show Transactions");
			System.out.println("6. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Account No: ");
				int accNo = sc.nextInt();
				System.out.print("Initial Balance: ");
				double bal = sc.nextDouble();
				bank.createAccount(accNo, custId, bal); // logged-in customer only
				break;

			case 2:
				System.out.print("Account No: ");
				accNo = sc.nextInt();
				bank.viewAccount(accNo);
				break;

			case 3:
				System.out.print("Account No: ");
				accNo = sc.nextInt();
				System.out.print("Amount: ");
				double amt = sc.nextDouble();
				bank.deposit(accNo, amt);
				break;

			case 4:
				System.out.print("Account No: ");
				accNo = sc.nextInt();
				System.out.print("Amount: ");
				amt = sc.nextDouble();
				bank.withdraw(accNo, amt);
				break;

			case 5:
				System.out.print("Account No: ");
				accNo = sc.nextInt();
				txService.showTransactions(accNo);
				break;

			case 6:
				System.out.println("Thank you!");
				break;

			default:
				System.out.println("Invalid Choice");
			}

		} while (choice != 6);

		sc.close();
	}
}
