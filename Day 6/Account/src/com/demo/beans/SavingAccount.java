package com.demo.beans;

public class SavingAccount extends Account{
	final private int interestRate = 4;
	final private int minimumBal = 20000;
	private int chequeNo = 101;
	
	public SavingAccount() {
		super();
	}

	public SavingAccount(String fName, String lName, int mobileNo, String email) {
		super(fName,lName, mobileNo, email);
		chequeNo++;
		getId();
	}

	public int getChequeNo() {
		return chequeNo;
	}

//	public void setChequeNo(int chequeNo) {
//		this.chequeNo = chequeNo;
//	}

	@Override
	public String toString() {
		return "SavingAccount [First Name : " + getfName() + ", \n Last Name : " + getlName() + ",\n Mobile No. : "
				+ getMobileNo() + ",\n Email : " + getEmail() + ",\n ID : " + getId() + ",\n Interest Rate : "
				+ interestRate + ",\n Minimum Balance : " + minimumBal + ",\n Cheque No. : " + chequeNo + "] \n";
	}

	public int getInterestRate() {
		return interestRate;
	}

	public int getMinimumBal() {
		return minimumBal;
	}


	
	
	

}
