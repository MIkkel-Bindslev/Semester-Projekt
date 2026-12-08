package controller;

import model.CustomerContainer;

public class CustomerController {

		public Customer findCustomer(int phone) {
			return CustomerContainer.getInstance().findCustomer(phone);
			
		}
}
