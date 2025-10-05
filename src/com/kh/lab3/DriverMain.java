package com.kh.lab3;

import java.util.Scanner;

public class DriverMain {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

		
		// 1: Create account with $1500, then deposit
        System.out.print("Enter account number: ");
        String accNo = input.nextLine();

        BankAccount_KH account = new BankAccount_KH(accNo, 1500);
        System.out.println("Account created with balance: $" + account.getBalance());

        System.out.print("Enter deposit amount: ");
        double dep = input.nextDouble();
        account.deposit(dep);
        System.out.println("New balance after depositing $" + dep + " : $" + account.getBalance());

        // 2: Withdraw $600
        System.out.print("Enter withdrawal amount (Run 2): ");
        double w1 = input.nextDouble();
        account.withdraw(w1);
        System.out.println("New balance after withdrawing $" + w1 + " : $" + account.getBalance());

        // 3: Withdraw $2500
        System.out.print("Enter withdrawal amount (Run 3): ");
        double w2 = input.nextDouble();
        account.withdraw(w2);
        System.out.println("New balance after withdrawing $" + w2 + " : $" + account.getBalance());

        input.close();
	}

}
