package com.demo.beans;

public class Employee {
	private int Empid;
	private String EmpName;
	private String Joiningdt;
	private double Salary;
	
	@Override
	public int hashCode() {
		System.out.println("In hashcode method "+Empid);
		return Empid;
	}
	@Override
	public boolean equals(Object obj) {
		System.out.println("In Equals method"+this.Empid+"----"+((Employee)obj).Empid);
		return this.Empid==((Employee)obj).Empid;
	}
	
	public int compareTo(Employee o) {
		return this.Empid-o.Empid;
	}
	public Employee() {
		super();
	}

	public Employee(int empid, String empName, String joiningdt, double salary) {
		super();
		Empid = empid;
		EmpName = empName;
		Joiningdt = joiningdt;
		Salary = salary;
	}

	public int getEmpid() {
		return Empid;
	}

	public void setEmpid(int empid) {
		Empid = empid;
	}

	public String getEmpName() {
		return EmpName;
	}

	public void setEmpName(String empName) {
		EmpName = empName;
	}

	public String getJoiningdt() {
		return Joiningdt;
	}

	public void setJoiningdt(String joiningdt) {
		Joiningdt = joiningdt;
	}

	public double getSalary() {
		return Salary;
	}

	public void setSalary(double salary) {
		Salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [Empid=" + Empid + ", EmpName=" + EmpName + ", Joiningdt=" + Joiningdt + ", Salary=" + Salary
				+ "]";
	}
	
	
}


