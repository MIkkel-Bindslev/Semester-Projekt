package controller;

import model.Customer;
import model.Item;
import model.Quote;

public interface QuoteIf {

	public void createQuote();
	public void addCustomer();
	public Customer findCustomer();
	public void addItem();
	public Item findItem();
	public Quote confirm();
	
	
}
