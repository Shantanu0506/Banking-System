package banking_System;

import java.util.Scanner;

public class BankingSystem{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Full Name : ");
		String accHolder = sc.nextLine();
		System.out.println("Enter Account Number : ");
		String accNumber = sc.nextLine();
		System.out.println("Enter Branch Name : ");
		String branchName = sc.nextLine();
		System.out.println("Enter Brnch IFSC code :");
		String ifscCode = sc.nextLine();
		System.out.println("Enter Initial Balance : ₹");
		Double balance = sc.nextDouble();
		
		
		BankAccount account = new BankAccount(accHolder, accNumber, branchName, ifscCode, balance);
		int ch;
		
		do {
			
			System.out.println("\n====Features Offerd!!====");
			System.out.println("1. Deposite");
			System.out.println("2. Withdraw");
			System.out.println("3. Balance Check");
			System.out.println("4. Account Details");
			System.out.println("5. Transaction History");
			System.out.println("6. Exit");
		    ch =sc.nextInt();	
		    
		    switch(ch) {
		    case 1: System.out.println("Enter amount to deposite: ₹");
		    		double depoAmt = sc.nextInt();
		    		account.deposit(depoAmt);
		    		break;
		    
		    case 2: System.out.println("Enter amount to be withdraw: ₹");
		    		double withAmt = sc.nextInt();
		    		account.withdraw(withAmt);
		    		break;
		    		
		    case 3: System.out.println("Here is your balance details!");
		    		account.checkBal();
		    		break;
		    		
		    case 4: System.out.println("Here is your account details!");
		    		account.displayAcc();
		    		break;
		    		
		    case 5: System.out.println("Here is your transaction history!");
		    		account.showTransaction();
		    		break;
		    		
		    case 6: System.out.println("Thank you for wisiting!! Have a good day!!!");
		    		break;
		    		
		    default: System.out.println("Invalid input... Please try aggain!!");
		       
		    }
			
			
			
		}while(ch !=6);
		
		
		
	}
}