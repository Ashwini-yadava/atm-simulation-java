package com.gqt;

import java.util.HashMap;
import java.util.Scanner;



class ATM {
	private double depositeAmount;
	private double withdrawAmount;
	private double balanceAmount;

	public ATM(double depositeAmount, double withdrawAmount, double balanceAmount) {
		super();
		this.depositeAmount = depositeAmount;
		this.withdrawAmount = withdrawAmount;
		this.balanceAmount = balanceAmount;
	}

	public ATM() {
		super();
	}

	public double getDepositeAmount() {
		return depositeAmount;
	}

	public void setDepositeAmount(double depositeAmount) {
		this.depositeAmount = depositeAmount;
	}

	public double getWithdrawAmount() {
		return withdrawAmount;
	}

	public void setWithdrawAmount(double withdrawAmount) {
		this.withdrawAmount = withdrawAmount;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
}

interface AtmOperationInterface {
	void deposite(double depositeAmount) throws Exception;

	void withdraw(double withdrawAMount) throws Exception;

	void viewBalance() throws Exception;

	void viewminiStatement() throws Exception;

	void exit() throws Exception;
}

class AtmOperationInterefImpl implements AtmOperationInterface {
	ATM atm = new ATM();
	HashMap<Double, String> hm = new HashMap<Double, String>();

	public void deposite(double depositeAmount) throws Exception {
		if (depositeAmount % 100 == 0) {
			Thread.sleep(3000);
			hm.put(depositeAmount, ":Deposited");
			System.out.println("Rs" + depositeAmount + "/-has been deposited successfully");
			Thread.sleep(3000);
			atm.setBalanceAmount(atm.getBalanceAmount() + depositeAmount);
			viewBalance();
		}

		else {
			System.out.println("pls enter amount in multiple of 100's");
		}
	}

	public void withdraw(double withdrawAmount) throws Exception {
		if (withdrawAmount % 100 == 0) {
			if (withdrawAmount <= atm.getBalanceAmount()) {
				Thread.sleep(3000);
				hm.put(withdrawAmount, ":withdraw");
				System.out.println("collect the cash rs." + withdrawAmount + "/-....");
				atm.setBalanceAmount(atm.getBalanceAmount() - withdrawAmount);
				viewBalance();

			} else {
				System.out.println("insufficient balance");
			}

		} else {
			System.out.println("please enter amount in multiples of 100's");
		}

	}

	public void viewBalance() {
		System.out.println("Available balance=" + atm.getBalanceAmount());
	}

	public void viewminiStatement() {
		hm.forEach((i, j) -> System.out.println(i + " " + j));
	}

	public void exit() throws Exception {
		Thread.sleep(3000);
		System.out.println("colect yor cash");
		System.out.println("thanks for using SBI Bank");
		System.exit(0);

	}

}

public class SBIBank {

	public static void main(String[] args) throws Exception {
		int accountNumber = 12345;
		int password = 123;
		AtmOperationInterface a = new AtmOperationInterefImpl();
		Scanner scan = new Scanner(System.in);
		System.out.println("welcome to SBI Atm");

		// accepting account details
		System.out.println("Enter account number:");
		int an = scan.nextInt();
		System.out.println("Enter password:");
		int pwd = scan.nextInt();
		if (an == accountNumber && pwd == password) {
			while (true) {
				System.out.println();
				Thread.sleep(3000);
				System.out.println("\n1deposite\n2.withdraw\n3.balance\n4.ministatement\n5.exit");
				System.out.println("\n Enter your choice");
				int choice = scan.nextInt();
				if (choice == 1) {
					System.out.println("Enter amount to be deposited");
					int depositeAmount = scan.nextInt();
					if (depositeAmount > 0) {
						a.deposite(depositeAmount);
					} else {
						System.out.println("invalid amount");
					}
				} else if (choice == 2) {
					System.out.println("Enter amount to be withdraw:");
					int withdrawAmount = scan.nextInt();
					if (withdrawAmount > 0) {
						a.withdraw(withdrawAmount);
					} else {
						System.out.println("invalid amount");
					}
				} else if (choice == 3) {
					a.viewBalance();
				} else if (choice == 4) {
					a.viewminiStatement();
				} else if (choice == 5) {
					a.exit();
				} else {
					System.out.println("invalid choice");
				}

			}
		} else {
			System.out.println("invalid amount number or password");
		}
	}
}
