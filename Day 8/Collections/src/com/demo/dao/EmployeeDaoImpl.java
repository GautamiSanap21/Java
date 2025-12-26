package com.demo.dao;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.demo.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
    static List<Employee> elist;
    static {
    	elist=new ArrayList<>();
    	elist.add(new Employee(100,"Manjiri",45678,LocalDate.of(2024, 11, 12)));
    	elist.add(new Employee(101,"Gauri",55678,LocalDate.of(2023, 11, 12)));
    	elist.add(new Employee(103,"Kanchan",35678,LocalDate.of(2020, 11, 12)));
    }

	@Override
	public boolean save(Employee e) {
		elist.add(e);
		return true;
		
	}
	@Override
	public List<Employee> findAll() {
		return elist;
	}
	@Override
	public Employee findById(int eid) {
		//indexOf calls equals method internally 
		//equals method is written in employee class
		int pos=elist.indexOf(new Employee(eid));
		if(pos!=-1) {
			return elist.get(pos);
		}
		return null;
	}
	@Override
	public boolean removeById(int eid) {
		//remove calls equals method internally 
				//equals method is written in employee class
		return elist.remove(new Employee(eid));
	}
	
	@Override
	public Employee findBySal(double sal) {
		//indexOf calls equals method internally 
		//equals method is written in employee class
		int pos1=elist.indexOf(new Employee(sal));
		if(pos1!=-1) {
			return elist.get(pos1);
		}
		return null;
	}
	
	@Override
	public boolean removeBySal(double sal) {
		//remove calls equals method internally 
				//equals method is written in employee class
		return elist.remove(new Employee(sal));
	}

	@Override
	public List<Employee> findByName(String nm) {
		/*List<Employee> temp=new ArrayList<>();
		for(Employee e:elist) {
			if(e.getEname().equals(nm)) {
				temp.add(e);
			}
		}*/
		List<Employee> temp= elist.stream()
		                    .filter(emp->emp.getEname().equals(nm))
		                    .collect(Collectors.toList());
		
		if(temp.size()>0) {
			return temp;
		}
		return null;
	}
	
	@Override
	public boolean modifySal(int eid) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter salary");
		int salary = sc.nextInt();
		Employee e = findById(eid);
		if(e!=null) {
			e.setSal(salary);
			return true;
		}
		return false;
	}
	@Override
	public List<Employee> sortBySal() {
		return elist;
	}
}
