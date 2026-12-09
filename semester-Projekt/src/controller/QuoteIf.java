package controller;

import model.Customer;
import model.Item;
import model.Quote;

public interface QuoteIf {

	public void createQuote();
	public Quote confirm();
	Customer addCustomer(int phone);
	Item addItem(int id, int quantity);
	
	
}
