package com.demo.service;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.demo.beans.Account;
import com.demo.beans.CurrentAccount;
import com.demo.beans.DematAccount;
import com.demo.beans.SavingAccount;

public class AccountServices {
	static Account[] accArr;
	static int count;
	
	static {
		accArr = new Account[100];
		
		accArr[0] = new SavingAccount("Abc","Def",123456890,"abc@gmail.com");
		accArr[1] = new CurrentAccount(10, "Mno","Pqr",189712346,"mno@gmail.com");
//		accArr[2] = new DematAccount(3, 5000, "Tesla", 12, 675, new Date(2002,12,12), 776, new Date(2003,3,23), "Uvw","Xyz",238467890,"uvw@gmail.com");
		count = 4;
	}
	
	


	public static boolean addAccount() {
		Scanner sc = new Scanner(System.in);
		int ch = sc.nextInt();
		if(count<accArr.length) {
			System.out.print("Enter First Name: ");
			String fName = sc.next();
			System.out.print("Enter Last Name: ");
			String lName = sc.next();
			System.out.print("Enter Mobile No.: ");
			int mobileNo = sc.nextInt();
			System.out.println("Enter Email:");
			String email = sc.next();
			
			if(ch == 1) {
				accArr[count] = new SavingAccount(fName,lName,mobileNo,email);
				count++;
			}else if(ch == 2) {
				System.out.println("Enter no of transactions per day:");
				int noOfTransPDay = sc.nextInt();
				accArr[count] = new CurrentAccount(noOfTransPDay,fName,lName,mobileNo,email);
				count++;
			}else {
				System.out.println("Enter rate of interest: ");
				int interestRate = sc.nextInt();
				System.out.println("Enter Minimum balance: ");
				int minimumBal = sc.nextInt();
				System.out.println("Enter name of share: ");
				String shareName = sc.next();
				System.out.println("Enter no of shares: ");
				int noOfShares = sc.nextInt();
				System.out.println("Enter buying price: ");
				int buyingPrice = sc.nextInt();
				System.out.println("Enter date of purchase: ");
				String purchaseDate = sc.next();
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date dt = null;
				try {
					Date dt1 = sdf.parse(purchaseDate);
				}catch(ParseException e){
					e.printStackTrace();
				}
				
				System.out.println("Enter Selling Price: ");
				int sellingPrice = sc.nextInt();
				System.out.println("Enter sellingDate: ");
				String sellingDate = sc.next();
				accArr[count] = new DematAccount(interestRate,minimumBal,shareName,noOfShares,buyingPrice,purchaseDate,sellingPrice,sellingDate,fName,lName,mobileNo,email, sellingDate);
				count++;
			}
			return true;
		}
		return false;
	}


	public static void showAccounts() {
		for (Account a : accArr) {
			if (a!=null) {
				
				System.out.println(a);
			}
		}
	}


	public static void showOnlySaving() {
		for (Account a : accArr) {
			if (a instanceof SavingAccount && a!=null) {
				
				System.out.println(a);
			}
		}
	}
	
	public static void showOnlyCurrent() {
		for (Account a : accArr) {
			if (a instanceof CurrentAccount && a!=null) {
				
				System.out.println(a);
			}
		}
	}
	
	public static void showOnlyDemat() {
		for (Account a : accArr) {
			if (a instanceof DematAccount && a!=null) {
				
				System.out.println(a);
			}
		}
	}
}