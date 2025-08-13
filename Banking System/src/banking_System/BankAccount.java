package banking_System;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
	private String accHolderName;
	private String accNumber;
	private String branchName;
	private String ifscCode;
	private double balance;
	private List<String> transaction;
	
	public BankAccount(String accHolderName, String accNumber, String branchName, String ifscCode, double balance) {
		super();
		this.accHolderName = accHolderName;
		this.accNumber = accNumber;
		this.branchName = branchName;
		this.ifscCode = ifscCode;
		this.balance = balance;
		this.transaction = new ArrayList<>();
		transaction.add("Account created with balance ₹"+balance);
	}
	
	//deposit method
	public void deposit(double amount) {
		if(amount >0) {
			balance = balance+amount;
			String record = "Deposited ₹"+ amount +" | Balance : ₹"+balance;
			transaction.add(record);
			System.out.println(record);
		} else {
			System.out.println("Must deposite positive amount!");
		}
	}
	
	
	//withdraw method
	public void withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance = balance - amount;
			String record = "Withdraw ₹"+ amount + " | Balance ₹"+ balance;
			transaction.add(record);
			System.out.println(record);
		} else if(amount > balance) {
			System.out.println("Your account has insufficient balance!");
		} else {
			System.out.println("Enter positive amount to withdraw");
		}
	}
	
	//balance check
	public void checkBal() {
		System.out.println("Current Balance is : ₹"+balance);
	}
	
	
	//display account information
	public void displayAcc() {
		System.out.println("Account Holder Name : "+accHolderName);
		System.out.println("Account Number : "+accNumber);
		System.out.println("Account Balance : "+balance);
		System.out.println("Branch Name : "+branchName);
		System.out.println("IFSC code : "+ifscCode);
	}
	
	//transaction history
	public void showTransaction() {
		System.out.println("\n==== Your Transaction History ====");
		if(transaction.isEmpty()) {
			System.out.println("No transaction is done yet!");
		} else {
			for(String t : transaction) {
				System.out.println(t);
			}
		}
	}
	
	
}
	
	
	
