package com.demo.beans;

public class Items {
	private int iId;
	private String iName;
	private int iQuantity;
	private double iPrice;
	
	public Items() {
		super();
	}


	public Items(int iId, String iName, int iQuantity, double iPrice) {
		super();
		this.iId = iId;
		this.iName = iName;
		this.iQuantity = iQuantity;
		this.iPrice = iPrice;
	}


	public Items(int iId) {
		super();
		this.iId = iId;
	}


	public int getiId() {
		return iId;
	}


	public void setiId(int iId) {
		this.iId = iId;
	}


	public String getiName() {
		return iName;
	}


	public void setiName(String iName) {
		this.iName = iName;
	}


	public int getiQuantity() {
		return iQuantity;
	}


	public void setiQuantity(int iQuantity) {
		this.iQuantity = iQuantity;
	}


	public double getiPrice() {
		return iPrice;
	}


	public void setiPrice(double iPrice) {
		this.iPrice = iPrice;
	}


	@Override
	public String toString() {
		return "Items [iId=" + iId + ", iName=" + iName + ", iQuantity=" + iQuantity + ", iPrice=" + iPrice + "]";
	}

	@Override
	public boolean equals(Object obj) {
		System.out.println("in equals of items");
		return this.iId == ((Items)obj).iId;
	}
	
}
