package controller;

import model.Customer;
import model.Item;
import model.OrderLineItem;
import model.Quote;

public interface QuoteIf {

	public void createQuote();

	public Quote confirm();

	Customer addCustomer(int phone);

	OrderLineItem addItem(int id, int quantity);

	public Quote getQuote();
	
}
