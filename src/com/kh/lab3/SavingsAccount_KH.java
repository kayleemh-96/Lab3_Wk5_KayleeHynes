package com.kh.lab3;


public class SavingsAccount_KH extends BankAccount_KH {

	public SavingsAccount_KH(String accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}
@Override
public void withdraw(double amount) {
	if (balance - amount < 50) {
		System.out.println("Withdrawal denied. Balance cannot fall below $50.00");
	} else {
		super.withdraw(amount);
	}
}
}
