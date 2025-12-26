package com.demo.beans;

import java.util.Date;

public class DematAccount extends Account {
	private int interestRate;
	private int minimumBal;
	private String shareName;
	private int noOfShares;
	private int buyingPrice;
	private String purchaseDate;
	private int sellingPrice;
	private String sellingDate;
	
	
	public DematAccount() {
		super();
	}
	
	
	public DematAccount(int interestRate, int minimumBal, String shareName, int noOfShares, int buyingPrice,
			String purchaseDate, int sellingPrice, String sellingDate, String fName, String lName, int mobileNo, String email, String id) {
		super(fName,lName, mobileNo, email);
		this.interestRate = interestRate;
		this.minimumBal = minimumBal;
		this.shareName = shareName;
		this.noOfShares = noOfShares;
		this.buyingPrice = buyingPrice;
		this.purchaseDate = purchaseDate;
		this.sellingPrice = sellingPrice;
		this.sellingDate = sellingDate;
		getId();
	}


	@Override
	public String toString() {
		return "dematAccount [First Name : " + getfName() + ", \n Last Name : " + getlName() + ",\n Mobile No. : "+ getMobileNo() +",\n Email : " + getEmail() + ",\n ID : " + getId() +  "\nInterest Rate : " + interestRate + ",\n Minimum Balance  : " + minimumBal + ",\n Name Of Share : " + shareName
				+ ",\n Number Of Shares : " + noOfShares + ",\n Buying Price : " + buyingPrice + ",\n Date Of Purchase : " + purchaseDate
				+ ",\n Selling Price : " + sellingPrice + ",\n Selling Date : " + sellingDate + "]\n";
	}


	public int getInterestRate() {
		return interestRate;
	}


	public void setInterestRate(int interestRate) {
		this.interestRate = interestRate;
	}


	public int getMinimumBal() {
		return minimumBal;
	}


	public void setMinimumBal(int minimumBal) {
		this.minimumBal = minimumBal;
	}


	public String getShareName() {
		return shareName;
	}


	public void setShareName(String shareName) {
		this.shareName = shareName;
	}


	public int getNoOfShares() {
		return noOfShares;
	}


	public void setNoOfShares(int noOfShares) {
		this.noOfShares = noOfShares;
	}


	public int getBuyingPrice() {
		return buyingPrice;
	}


	public void setBuyingPrice(int buyingPrice) {
		this.buyingPrice = buyingPrice;
	}


	public String getPurchaseDate() {
		return purchaseDate;
	}


	public void setPurchaseDate(String purchaseDate) {
		this.purchaseDate = purchaseDate;
	}


	public int getSellingPrice() {
		return sellingPrice;
	}


	public void setSellingPrice(int sellingPrice) {
		this.sellingPrice = sellingPrice;
	}


	public String getSellingDate() {
		return sellingDate;
	}


	public void setSellingDate(String sellingDate) {
		this.sellingDate = sellingDate;
	}
	
	
	
	
	
	
}
