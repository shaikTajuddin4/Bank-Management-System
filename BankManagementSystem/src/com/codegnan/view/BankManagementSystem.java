package com.codegnan.view;

import java.util.Scanner;

import com.codegnan.service.BankService;

public class BankManagementSystem {

	public static void main(String[] args) {
		BankService service = new BankService();
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
		System.out.println("Enter your \n"
				+ "1.Create customer\n"
				+ "2.Create Account\n"
				+ "3.Deposit\n"
				+ "4.withdraw\n"
				+ "5.view balance\n"
				+ "6.view Account Details\n"
				+ "7.Exit\n");
		 choice = sc.nextInt();
		switch(choice) {
		case 1->{
			System.out.println("Enter Id");
			int id = sc.nextInt();
			System.out.println("Enter Name");
			String name = sc.next();
			service.createCustomer(id,name);
		}
		case 2->{
			System.out.println("Enter Customer Id");
			int c_id = sc.nextInt();
			System.out.println("Enter Account id");
			int ac_id = sc.nextInt();
			System.out.println("Enter Account name");
			String name = sc.next();
			System.out.println("Enter Account type");
			String type = sc.next();
			System.out.println("Enter  Balance");
			double balance = sc.nextDouble();
			service.createAccount(c_id,ac_id,name,type,balance);
		}
		case 3->{
			System.out.println("Enter your account number");
			int acc_no = sc.nextInt();
			System.out.println("Enter  amount to deposit");
			double balance = sc.nextDouble();
			service.deposit(acc_no,balance);
		}
		case 4->{
			System.out.println("Enter your account number");
			int acc_no = sc.nextInt();
			System.out.println("Enter  amount to withdraw");
			double balance = sc.nextDouble();
			service.withdraw(acc_no,balance);
		}
		case 5->{
			System.out.println("Enter your account number");
			int acc_no = sc.nextInt();
			service.viewBalance(acc_no);
		}
		case 6->{
			System.out.println("Enter your account number");
			int acc_no = sc.nextInt();
			service.viewAccount(acc_no);
		}
		case 7 ->{
			System.out.println("Thank you for visiting\n Byee...");
		
		}
		default ->{
			System.out.println("Invalid Choice...");
		}
		}
		}while(choice!=7);
	}

}
