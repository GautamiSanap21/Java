package com.demo.service;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.demo.beans.Customer;
import com.demo.beans.Items;

public interface OrderServices {

	boolean addNewCustomer();

	Map<Customer, List<Items>> displayAll();

	Entry<Customer, List<Items>> findByCustomer(int cid);

	boolean deleteById(int cid);

	boolean addNewItem(int cid, Items items);

	boolean removeByItemId(int iid, int cid);


}
