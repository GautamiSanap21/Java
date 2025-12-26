package com.demo.test;

import java.util.Scanner;

import com.demo.exception.WrongNumberException;
public class TestGuessNumber {

	public static void main(String[] args) {
		int num = 45;
		Scanner sc = new Scanner(System.in);
		while(true) {
			try {
				System.out.println("Enter number");
				int num1 = sc.nextInt();
				if(num == num1) {
					System.out.println("Right guess");
				}else {
					if(num1<num) {
						throw new WrongNumberException("Smaller");
					}else {
						throw new WrongNumberException("Greater");
					}
				}
			}catch(WrongNumberException e){
				System.out.println(e.getMessage());
			}
		}

	}

}
