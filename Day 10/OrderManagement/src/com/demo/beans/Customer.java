package com.demo.beans;

public class Customer {
	private int cId;
	private String cName;
	private String mobNo;
	
	public Customer() {
		super();
	}

	public Customer(int cId, String cName, String mobNo) {
		super();
		this.cId = cId;
		this.cName = cName;
		this.mobNo = mobNo;
	}

	public Customer(int cid) {
		super();
		this.cId = cId;
	}

	public int getcId() {
		return cId;
	}

	public void setcId(int cId) {
		this.cId = cId;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public String getMobNo() {
		return mobNo;
	}

	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}

	@Override
	public String toString() {
		return "Customer [cId=" + cId + ", cName=" + cName + ", mobNo=" + mobNo + "]";
	}
	
	public boolean equals(Object obj) {
		System.out.println("in equals of customer");
		return this.cId == ((Customer)obj).cId;
	}
	
	
	public int hashCode() {
		System.out.println("in hashCode method of customer");
		return cId;
	}
	

}
