package com.demo.test;

import java.util.Iterator;
import java.util.Vector;

public class TestVector {

	public static void main(String[] args) {
		Vector<Integer> v=new Vector<>(10,5);
		System.out.println("Size "+ v.size());
		System.out.println("Capacity "+ v.capacity());
		for (int i = 0; i <= 10; i++) {
			v.add(i);
		}
		System.out.println("Size "+ v.size());
		System.out.println("Capacity "+ v.capacity());
		System.out.println(v);
		System.out.println(v.removeElement(2));
		System.out.println(v);
		System.out.println("Index of 4 is "+v.indexOf(4));
		System.out.println("Contains 3 :"+v.contains(3));
		System.out.println(v.set(7, 77));//replace the number on the 7th index with 77
		System.out.println(v);
		System.out.println(v.subList(2, 4));//first one include and last one exclude
		v.removeAllElements();
		System.out.println(v);
	}

}
