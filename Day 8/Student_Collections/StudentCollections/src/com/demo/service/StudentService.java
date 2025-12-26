package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	boolean addNewStudent();

	List<Student> displayAll();

	List<Student> sortById();

	List<Student> sortByName();
	

}
