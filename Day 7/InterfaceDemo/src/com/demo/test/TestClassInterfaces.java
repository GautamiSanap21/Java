package com.demo.test;

import com.demo.beans.ClassA;
import com.demo.interfaces.Interface1;
import com.demo.interfaces.Interface2;

public class TestClassInterfaces {
   public static void main(String[] args) {
	ClassA ob=new ClassA();
	ob.m2(10);
    Interface1 ob2=new ClassA();
    ob2.m1();
    ((ClassA) ob2).m3();
    Interface2 ob3=new ClassA();
    ((ClassA)ob3).m1();
   }
}