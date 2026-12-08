package model;

import java.util.HashMap;

public class CustomerContainer {
	private static CustomerContainer instance;
	private HashMap<Integer, Customer> customers;
	
	public static CustomerContainer getInstance() {
		if (instance == null) {
			instance = new CustomerContainer();
		}
		return instance;
	}
		private CustomerContainer() {
			customers = new HashMap<>();
		}

		public void addCustomer(Customer customer) {
			customers.put(customer.getPhone(), customer);
			
			
		}
		
		public Customer findCustomer(int phone) {
			return customers.get(phone);
			
	
		}
	
}





