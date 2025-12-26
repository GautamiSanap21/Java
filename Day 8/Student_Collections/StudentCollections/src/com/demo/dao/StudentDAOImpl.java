package com.demo.dao;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.demo.beans.Student;

public class StudentDAOImpl implements StudentDAO {
	static List<Student> slist;
	static {
		slist = new ArrayList<>();
		slist.add(new Student(1,"abc", 67,78,46));
		slist.add(new Student(2,"xyz", 56,78,76));
		slist.add(new Student(3,"mno", 78,89,87));
		
	}
	@Override
	public boolean save(Student s) {
		slist.add(s);
		return true;
	}
	@Override
	public List<Student> showAll() {
		
		return slist;
	}
//	@Override
//	public List<Student> sortId() {
//		List<Student> lst = new ArrayList<>();
//		for (Student s : slist) {
//			lst.add(s);
//		}
//		Comparable<Student> st = (ob1)->{
//			System.out.println("in function comparator");
//			return ob1.getId().compare();
//		}
//		lst.sort(null);
//		return null;
//	}
	@Override
	public List<Student> sortName() {
		List<Student> lst=new ArrayList<>();
		for(Student s:slist) {
			lst.add(s);
		}
		Comparator<Student> st=(ob1,ob2)->{
			System.out.println("in functional c");
			return ob1.getName().compareTo(ob2.getName());
		};
		lst.sort(st);
		return lst;
	}
@Override
public List<Student> sortId() {
	// TODO Auto-generated method stub
	return null;
}

}
