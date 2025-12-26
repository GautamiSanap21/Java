package com.demo.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.demo.beans.Customer;
import com.demo.beans.Items;

public class OrderDAOImpl implements OrderDAO {
	static Map<Customer, List<Items>> hm;
	static {
		hm = new HashMap<>();
		Customer c1 = new Customer(1, "ABC", "126378912");
		List<Items> lst = new ArrayList<>();
		lst.add(new Items(100,"Chair", 5, 1000));
		lst.add(new Items(101,"Table", 5, 3000));
		lst.add(new Items(102,"TV", 2, 100000));
		hm.put(c1, lst);
		
		Customer c2 = new Customer(2, "def", "17678912");
		List<Items> lst1 = new ArrayList<>();
		lst1.add(new Items(103,"Pen", 5, 200));
		lst1.add(new Items(104,"Pencil", 5, 100));
		lst1.add(new Items(105,"Book", 2, 1000));
		hm.put(c2, lst1);
		
	}

	@Override
	public boolean save(Customer c1, List<Items> lst) {
		if(!hm.containsKey(c1)) {
			hm.put(c1, lst);
			return true;
		}
		return false;
	}

	@Override
	public Map<Customer, List<Items>> showAll() {
		return hm;
	}

	@Override
	public Entry<Customer, List<Items>> findById(int cid) {
		Set<Map.Entry<Customer,List<Items>>> cset = hm.entrySet();
		for(Map.Entry<Customer, List<Items>> e:cset) {
			if(e.getKey().getcId() == cid)
				return e;
		}
		return null;
	}

	@Override
	public boolean removeById(int cid) {
		List<Items> lst = hm.remove(new Customer(cid));
		return lst!=null;
	}
	
	@Override
	public boolean deleteById(int iid,int cid) {
		List<Items> lst = hm.get(new Customer(cid));
		if(lst != null) {
			return lst.remove(new Items(iid));
		}
		return false;
	}

	@Override
	public boolean saveNewItem(int cid, Items items) {
		List<Items> lst = hm.get(new Customer(cid));
		if(lst != null) {
			lst.add(items);
			return true;
		}
		return false;
	}

	
}
