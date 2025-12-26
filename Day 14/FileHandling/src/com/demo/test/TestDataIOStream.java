package com.demo.test;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class TestDataIOStream {

	public static void main(String[] args) {
		try (DataInputStream dis = new DataInputStream(new FileInputStream("myfile.txt"));
				DataOutputStream dos = new DataOutputStream(new FileOutputStream("myfile.txt"));) {
			System.out.println("file is open");
			dos.writeInt(32);
			dos.writeChar('A');
			dos.writeDouble(23.34);
			int num = dis.readInt();
			char c = dis.readChar();
			double d = dis.readDouble();
			System.out.println(num);
			System.out.println(c);
			System.out.println(d);

		} catch (IOException e1) {
			e1.printStackTrace();
		}

	}

}
