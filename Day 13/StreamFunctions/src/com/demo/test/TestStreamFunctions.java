package com.demo.test;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestStreamFunctions {

	public static void main(String[] args) {
		List<Integer> lst = List.of(2,3,4,6);
		
		//maximum number
		Optional<Integer> maxNum = lst.stream().max(Integer::compare);
		System.out.println("Maxnum is: "+maxNum.get());

		//minimum number
		Optional<Integer> minNum = lst.stream().min(Integer::compare);
		System.out.println("Minimum is: "+minNum.get());

		//maximum odd number
		Optional<Integer> maxOdd = lst.stream().filter(e-> e%2 != 0).max(Integer::compare);
		System.out.println("Maximum Odd Number is: "+maxOdd.get());

		//first > 5 
		Optional<Integer> op = lst.stream().filter(e-> e>5).findFirst();
		if (op.isPresent()) {
			System.out.println("First Number which is greater than 5 is: "+op.get());
		}
		
		//squares of all elements in list
		List<Integer> lst1 = lst.stream().map(e-> e*e).collect(Collectors.toList());
		System.out.println("Squares are: "+lst1);
		
		//String with maximum length
		List<String> lss = List.of("Hello" , "Welcome", "Test");
		Optional<String> op1 = lss.stream().reduce((acc,str)-> acc.length()>str.length()?acc:str);
		System.out.println("String with Maximum length: "+op1.get());

	}

}
