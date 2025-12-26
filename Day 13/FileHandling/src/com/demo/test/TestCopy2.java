package com.demo.test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

//Autoclosable Reserve Block
public class TestCopy2 {
	public static void main(String[] args) {
		try (FileInputStream fis = new FileInputStream("myfile.txt");
			FileOutputStream fos = new FileOutputStream("myfilecopy.txt", true);) {

			int i = fis.read();
			System.out.println(i);
			while (i != -1) {
				fos.write(i);
				i = fis.read();
				System.out.println(i);
			}
//			fis.close();//if you are using the autoclosable block, so this is not mandatory
//			fos.close();
//			
		} catch (IOException e) {

			e.printStackTrace();
		}

	}
}
