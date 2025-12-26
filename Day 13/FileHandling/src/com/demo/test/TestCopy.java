package com.demo.test;

import java.io.FileInputStream;
//import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

//Copy the contents of one file to another
public class TestCopy {

	public static void main(String[] args) {
		try {

			FileInputStream fis = new FileInputStream("myfile.txt");
			FileOutputStream fos = new FileOutputStream("myfilecopy.txt", true);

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
