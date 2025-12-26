package com.demo.test;


//we can't store the duplicate data in sets (then whatever the type of set is)
import java.util.Set;
import java.util.TreeSet;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetPr {

	public static void main(String[] args) {
		
		//data stored in random order
		Set<Integer> iset = new HashSet();
		System.out.println(iset.size());
		iset.add(23);
		System.out.println(iset.size());
		iset.add(34);
		System.out.println(iset.size());
		iset.add(45);
		System.out.println(iset.size());
		iset.add(45);
		System.out.println(iset.size());
		iset.add(56);
		System.out.println(iset.size());
		iset.add(66);
		System.out.println(iset.size());
		iset.add(76);
		System.out.println(iset.size());
		iset.add(67);
		System.out.println(iset.size());
		System.out.println(iset);
		iset.clear();
		System.out.println(iset);
		
		
		
		//data stored in sequential order as we entered
		Set<Integer> iset1 = new LinkedHashSet<>();
		System.out.println(iset1.size());
		iset1.add(23);
		System.out.println(iset1.size());
		iset1.add(34);
		System.out.println(iset1.size());
		iset1.add(45);
		System.out.println(iset1.size());
		iset.add(45);
		System.out.println(iset.size());
		iset1.add(56);
		System.out.println(iset1.size());
		iset1.add(66);
		System.out.println(iset1.size());
		iset1.add(76);
		System.out.println(iset1.size());
		iset1.add(67);
		System.out.println(iset1.size());
		System.out.println(iset1);
		
		
		//data stored in Sorted order
		Set<Integer> iset2 = new TreeSet<>();
		System.out.println(iset2.size());
		iset2.add(23);//1
		System.out.println(iset2.size());
		iset2.add(34);//2
		System.out.println(iset2.size());
		iset2.add(45);//3
		System.out.println(iset2.size());
		iset.add(45);
		System.out.println(iset.size());
		iset2.add(56);//4
		System.out.println(iset2.size());
		iset2.add(66);//4
		System.out.println(iset2.size());
		iset2.add(76);//4
		System.out.println(iset2.size());
		iset2.add(67);//5
		System.out.println(iset2.size());
		System.out.println(iset2);
		
		

	}

}
