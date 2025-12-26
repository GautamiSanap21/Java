package com.demo.test;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Employee;

public class TestBufferedReaderWriter {

	public static void main(String[] args) {
		List<Employee> lst=new ArrayList<>();
		try(
		BufferedReader br=new BufferedReader(new FileReader("empdata.txt"));
		){
		
			String line=br.readLine();
			while(line!=null) {
				String[] arr=line.split(",");
				
				Employee emp=new Employee();
				emp.seteId(Integer.parseInt(arr[0]));
				emp.seteName(arr[1]);  
				emp.setDesg(arr[2]);
				emp.setSal(Double.parseDouble(arr[3]));
				lst.add(emp);
				line=br.readLine();
			}
			
			lst.forEach(System.out::println);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}		
         lst.add(new Employee(34,"xxxx","admin",45678));
         lst.add(new Employee(35,"abcd","manager",20435));
         lst.add(new Employee(36,"pqrs","admin",98765));
         try(BufferedWriter bw=new BufferedWriter(new FileWriter("empdata.txt",true));){
        	 
        
			for(Employee e:lst) {
        		 String str=e.geteId()+","+e.geteName()+","+e.getDesg()+","+e.getSal()+"\n";
        		 bw.write(str);
        	}
         } catch (IOException e) {
			e.printStackTrace();
		}
	}

}
