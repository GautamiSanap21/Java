package com.demo.test;
import java.util.Scanner;
import com.demo.service.AccountServices;

public class testAccount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("1.Add new account\n2.Display All Accounts\n3.Display only saving accounts:\n");
			System.out.println("4.Display only current account\n5.Display only Demat Accounts:\n6.Exit");
			choice = sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("1.Saving account\n2.Current account\n3.Demat account");
				boolean status = AccountServices.addAccount();
				if(status) {
					System.out.println("Account added successfully");
				}else {
					System.out.println("Error : account not added");
				}
				break;
		
			case 2:
				AccountServices.showAccounts();
				break;
			case 3:
				AccountServices.showOnlySaving();
				break;
			case 4:
				AccountServices.showOnlyCurrent();
				break;
			case 5:
				AccountServices.showOnlyDemat();
				break;
			case 6:
				System.out.println("Thank you for visiting!");
				break;
			}
		}while(choice != 6);		
	}
}
