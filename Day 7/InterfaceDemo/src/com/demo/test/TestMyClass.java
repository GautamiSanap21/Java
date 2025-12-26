package com.demo.test;

import com.demo.beans.MyClass;
import com.demo.interfaces.Inter1;


public class TestMyClass {

	public static void main(String[] args) {
		MyClass ob = new MyClass();
		int add1 = ob.add(2,1,3);
		int max1 = ob.max(3,8);
		int max2 = ob.max(9,1,23);
		System.out.println(add1);
		System.out.println(max1);
		System.out.println(max2);
	}
}
