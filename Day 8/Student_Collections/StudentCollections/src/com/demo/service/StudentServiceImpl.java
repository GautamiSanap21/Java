package com.demo.service;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Student;
import com.demo.dao.StudentDAO;
import com.demo.dao.StudentDAOImpl;

public class StudentServiceImpl implements StudentService {
	private StudentDAO sdao;
	
	public StudentServiceImpl() {
		sdao =  new StudentDAOImpl();
	}

	public boolean addNewStudent() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		String name = sc.next();
		System.out.println("Enter ID");
		int id = sc.nextInt();
		System.out.println("Enter Marks(M1)");
		int m1 = sc.nextInt();
		System.out.println("Enter Marks(M2)");
		int m2 = sc.nextInt();
		System.out.println("Enter Marks(M3)");
		int m3 = sc.nextInt();
		Student s = new Student(id,name,m1,m2,m3);
		return sdao.save(s);
		
		
		
		
		
		
	}

	@Override
	public List<Student> displayAll() {
		
		return sdao.showAll();
	}

	@Override
	public List<Student> sortById() {
		
		return sdao.sortId();
	}

	@Override
	public List<Student> sortByName() {
		return sdao.sortName();
	}

	
}
