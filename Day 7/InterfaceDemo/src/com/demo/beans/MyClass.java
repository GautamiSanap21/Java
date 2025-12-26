package com.demo.beans;

import com.demo.interfaces.Inter1;

public class MyClass implements Inter1{
	public int add(int x,int...arr) {
		int sum = x;
		for(int a:arr) {
			sum += a;
		}
		return sum;
	}
	
	public int max(int x,int y) {
		return (x>y?x:y);
	}
	
	public int max(int x,int y,int z) {
		return (x>y?(x>z?x:z):(y>z?y:z));
	}

	@Override
	public void add(int x, int y) {
		System.out.println("in add method");
	}

}
