package com.demo.test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

//Append
public class TestCopy1 {
	public static void main(String[] args) {
		try {
			FileInputStream fis = new FileInputStream("myfile.txt");
//			FileOutputStream fos = new FileOutputStream("myfilecopy.txt");//every time you run the code the data is overwrite(first data is remove and then new data will be inserted
			FileOutputStream fos = new FileOutputStream("myfilecopy.txt", true);// this will append the data(does-not affect the previous one)

			int i = fis.read();
			System.out.println(i);
			while (i != -1) {
				fos.write(i);
				i = fis.read();
				System.out.println(i);
			}
			fis.close();
			fos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}
