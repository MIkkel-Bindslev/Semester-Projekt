package controller;

import model.Customer;
import model.Item;
import model.Quote;

public interface QuoteIf {

	public void createQuote();
	public Quote confirm();
	void addCustomer(int phone);
	void addItem(int id, int quantity);
	
	
}
