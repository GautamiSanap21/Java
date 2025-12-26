package com.demo.dao;

import java.util.List;

import com.demo.beans.Student;

public interface StudentDAO {

	boolean save(Student s);

	List<Student> showAll();

	List<Student> sortId();

	List<Student> sortName();

}
