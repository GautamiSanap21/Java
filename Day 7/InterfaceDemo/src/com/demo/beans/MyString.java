package com.demo.beans;

public class MyString {
	public static void main(String[] args) {
		String s1 = "Test";
		String s2 = "Test";
		String s3 = s2;
		String s4 = new String("Test");
		
		System.out.println("s1 == s2"+(s1 == s2));
		System.out.println("s1.equals(s2)"+(s1.equals(s2)));
		
		s1 = "Welcome";
		System.out.println("s2 == s4"+(s2==s4));
		System.out.println(s1.indexOf("l"));
		System.out.println(s1.toLowerCase());
		System.out.println(s1.toUpperCase());
		System.out.println(s1.contains("come"));
		
		String s = "xx,yyy,zz-rrrr";
		System.out.println(s.charAt(6));
		String[] arr = s.split(",");
		System.out.println(s.split(","));
		String s5 = s.join(":", arr);
	
	}
	
}
