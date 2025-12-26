package com.demo.beans;

public class Employee {
	private int eid;
	private String ename;
	private String mobNo;
	private double sal;
	
	public Employee() {
		super();
	}

	public Employee(int eid, String ename, String mobNo, double sal) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.mobNo = mobNo;
		this.sal = sal;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getMobNo() {
		return mobNo;
	}

	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", mobNo=" + mobNo + ", sal=" + sal + "]";
	}
	
	
	
	
}
