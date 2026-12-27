package com.nit.vectorPrograms;

import java.util.Scanner;
import java.util.Vector;

public class VectorQuestion2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<BankAccount> v = new Vector<BankAccount>();
		System.out.println("Enter number of Bank accounts : ");
		int n = sc.nextInt();
		for(int i =1; i<=n;i++) {
			System.out.println("Enter account number, account holder name and balance.");
			int accountNumber = sc.nextInt();
			sc.nextLine();
			String accountHolderName = sc.nextLine();
			double balance = sc.nextDouble();
			v.add(new BankAccount (accountNumber,accountHolderName, balance));
		}
		BankAccount firstAccount = v.get(0);
		firstAccount.deposit(2000);
		firstAccount.withdraw(500);
		for(BankAccount e : v) {
			e.displau();
			System.out.println();
		}
		
	}

}

class BankAccount {
	private int accountNumber;
	private String accountHolderName;
	private double balance;

	public BankAccount(int accountNumber, String accountHolderName, double balance) {

		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}

	public void deposit(double amount) {
		
		if (amount >= 0) {
			System.out.println("Amount of " + amount + " is deposited successfully...!");
			balance += amount;
		} 
		else {
			System.out.println("Invalid deposit amount");
		}
	}
	public void withdraw(double amount) {
		
		if (amount >= 0&& amount<=balance) {
			System.out.println("Amount of " + amount + " is withdrawn successfully...!");
			balance -= amount;
		} 
		else {
			System.out.println("Invalid withdraw amount");
		}
	}
	public void displau() {
		System.out.println("Account number : "+accountNumber);
		System.out.println("Account HolderName : "+accountHolderName);
		System.out.println("Available balance : "+balance);
	}
}