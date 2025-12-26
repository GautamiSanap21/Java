package com.demo.beans;

public class CurrentAccount extends Account{
	final private int interestRate = 1;
	final private int minimumBal = 1000;
	private int noOfTransPDay;
	
	
	public CurrentAccount() {
		super();
	}



	public CurrentAccount(int noOfTransPDay, String fName, String lName, int mobileNo, String email) {
		super(fName,lName, mobileNo, email);
		this.noOfTransPDay = noOfTransPDay;
		getId();
	}


	public int getNoOfTransPDay() {
		return noOfTransPDay;
	}


	public void setNoOfTransPDay(int noOfTransPDay) {
		this.noOfTransPDay = noOfTransPDay;
	}


	public int getInterestRate() {
		return interestRate;
	}


	public int getMinimumBal() {
		return minimumBal;
	}
	
	
	public String toString() {
		return "CurrentAccount [First Name : " + getfName() + ", \n Last Name : " + getlName() + ",\n Mobile No. : "
				+ getMobileNo() + ",\n Email : " + getEmail() + ",\n ID : " + getId() +  ",\n Interest Rate : " + interestRate + ",\n Minimum Balance : " + minimumBal + ",\n Number Of Transactions/Day : "
				+ noOfTransPDay + "] \n";
	}
	
}
