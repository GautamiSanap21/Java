package com.demo.test;
import com.demo.beans.Employee;
//serialization

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class TestObjectIOStream {

	public static void main(String[] args) {
		List<Employee> lst = new ArrayList<>();
		lst.add(new Employee(1, "Abc", "Developer", 12345));
		lst.add(new Employee(2, "Def", "Tester", 45453));
		lst.add(new Employee(3, "Ghi", "Manager", 23435));
		
		try(
				ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("file2copy.txt",true))
				){
			
			for(Employee e:lst) {
				oos.writeObject(e);
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace()  ;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("file2.txt"));){
			
			while(true) {
				Employee e = (Employee) ois.readObject();
			System.out.println(e);
			}
		}catch(EOFException e) {
			System.out.println("Reached to end of file....");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();          
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}

}
