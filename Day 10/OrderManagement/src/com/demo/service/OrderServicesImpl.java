package com.demo.service;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.demo.beans.Customer;
import com.demo.beans.Items;
import com.demo.dao.OrderDAO;
import com.demo.dao.OrderDAOImpl;

public class OrderServicesImpl implements OrderServices {
	private OrderDAO odao;
	
	public OrderServicesImpl(){
		odao = new OrderDAOImpl();
	}
	
	
	@Override
	public boolean addNewCustomer() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Customer ID: ");
		int cId = sc.nextInt();
		System.out.print("Enter Customer Name: ");
		String cName = sc.next();
		System.out.print("Enter Mobile Number: ");
		String mobNo = sc.next();
		Customer c = new Customer(cId, cName, mobNo);
		List<Items> lst=new ArrayList<>();
		String ans=null;
		do {
		System.out.println("enter item id");
		int iId=sc.nextInt();
		System.out.println("enter item name");
		String iName=sc.next();
		System.out.println("enter item qty");
		int iQuantity=sc.nextInt();
		System.out.println("enter item price");
		double iPrice=sc.nextDouble();
		Items item=new Items(iId,iName,iQuantity,iPrice);
		lst.add(item);
		System.out.println("Do you want to continue(y/n)?");
		ans=sc.next();
		}while(ans.equals("y"));
		return odao.save(c,lst);
	}


	@Override
	public Map<Customer, List<Items>> displayAll() {
		return odao.showAll();
	}


	@Override
	public Entry<Customer, List<Items>> findByCustomer(int cid) {
		return odao.findById(cid);
	}


	@Override
	public boolean deleteById(int cid) {
		return odao.removeById(cid);
		
	}


	@Override
	public boolean addNewItem(int cid, Items items) {
		return odao.saveNewItem(cid,items);
	}


	@Override
	public boolean removeByItemId(int iid,int cid) {
		return odao.deleteById(iid, cid);
	}



}
