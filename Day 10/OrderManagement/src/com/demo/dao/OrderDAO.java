package com.demo.dao;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.demo.beans.Customer;
import com.demo.beans.Items;

public interface OrderDAO {

	boolean save(Customer c, List<Items> lst);

	Map<Customer, List<Items>> showAll();

	Entry<Customer, List<Items>> findById(int cid);

	boolean removeById(int cid);

	boolean deleteById(int iid,int cid);

	boolean saveNewItem(int cid, Items items);



}
