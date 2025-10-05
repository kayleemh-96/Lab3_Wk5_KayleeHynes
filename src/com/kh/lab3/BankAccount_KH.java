package com.kh.lab3;

public class BankAccount_KH {
	private final String accountNumber;
	protected double balance;
	
	public BankAccount_KH(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance= balance;
	}
	
	// money deposit
	public void deposit(double amount) {
		balance += amount;
	}

   // money withdraw
	public void withdraw(double amount) {
		if (amount > balance) {
			System.out.println("Insufficient funds.");
		} else {
		balance-= amount;
		System.out.println("Withdrew: $" + amount);
	  }
	}
	// return balance
	public double getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
}
