package com.demo.test;

import java.util.Scanner;
import java.util.Set;
import java.util.List;
import java.util.Map;

import com.demo.beans.Customer;
import com.demo.beans.Items;
import com.demo.service.OrderServices;
import com.demo.service.OrderServicesImpl;

public class TestOrderMngmntSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OrderServices oservices = new OrderServicesImpl();
		int choice  = 0;
		
		
		do {
			
			System.out.println("1.Add new Customer \n2. Display All");
			System.out.println("3. Display by Customer \n4.Delete Customer \n5.Add new item");
			System.out.println("6.Delete item from existing order\n7.Exit\nEnter Choice");
			choice = sc.nextInt();
			
			
			switch (choice) {
			case 1->{
				boolean status = oservices.addNewCustomer();
				if (status) {
					System.out.println("Added Successfully");
				}else {
					System.out.println("Not Added");
				}
				
			}
			case 2->{
				Map<Customer,List<Items>> omap=oservices.displayAll();
				Set<Customer> keys=omap.keySet();
				keys.forEach(c->System.out.println(c+"---->"+omap.get(c)));
							
			}
			case 3->{
				System.out.println("Enter customer id");
				int cid = sc.nextInt();
				Map.Entry<Customer, List<Items>> data=oservices.findByCustomer(cid);
				if(data != null) {
					System.out.println(data.getKey()+"---->"+data.getValue());
				}else {
					System.out.println("Not found");
				}
			}
			
			case 4->{
				System.out.println("Enter customer id");
				int cid = sc.nextInt();
				boolean status = oservices.deleteById(cid);
				if(status) {
					System.out.println("Deleted successfully");
				}else {
					System.out.println("Not found");
				}
			}
			
			case 5->{
				System.out.println("Enter item id");
				int iid = sc.nextInt();
				System.out.println("Enter item name");
				String iname = sc.next();
				System.out.println("Enter Quantity");
				int quantity = sc.nextInt();
				System.out.println("Enter price");
				double price = sc.nextDouble();
				System.out.println("Enter customer id");
				int cid = sc.nextInt();
				boolean status = oservices.addNewItem(cid,new Items(iid,iname,quantity,price));
				if(status) {
					System.out.println("Item added successfully");
				}else {
					System.out.println("Not added");
				}
			}
			case 6->{
				System.out.println("Enter customer id");
				int cid=sc.nextInt();
				System.out.println("Enter item id");
				int iid = sc.nextInt();
				boolean status = oservices.removeByItemId(iid,cid);
				if(status) {
					System.out.println("Deleted successfully");
				}else {
					System.out.println("not found");
				}
			}
			case 7->{
				System.out.println("Thank you");
			}
			default->{
				System.out.println("Invalid Choice");
				}
			}
		} while (choice!=7);
		
	
	}

}
