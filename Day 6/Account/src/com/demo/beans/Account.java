package com.demo.beans;

public class Account {
	private String fName;
	private String lName;
	private int mobileNo;
	private String email;
	static private String id;
	private int cnt = 0;
	public Account() {
		
	}
	public Account(String fName, String lName, int mobileNo, String email) {
		
		this.fName = fName;
		this.lName = lName;
		this.mobileNo = mobileNo;
		this.email = email;
		cnt++;
		id = fName+lName+cnt;
		
	}
	public String getfName() {
		return fName;
	}
	public void setfName(String fName) {
		this.fName = fName;
	}
	public String getlName() {
		return lName;
	}
	public void setlName(String lName) {
		this.lName = lName;
	}
	public int getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(int mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public static String getId() {
		return id;
	}
	
	@Override
	public String toString() {
		return "account [First Name : " + fName + ", \n Last Name : " + lName + ", \n Mobile No : " + mobileNo + ", \n Email : " + email + ", \n ID : "
				+ id + "]";
	}
	
	
	

}
