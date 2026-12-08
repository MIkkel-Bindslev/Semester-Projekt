package controller;

import model.Customer;
import model.Item;
import model.OrderLineItem;
import model.Private;
import model.Quote;
import model.SimpleItem;

public class QuoteControllerMOC implements QuoteIf {

	Customer c;
	Item i;
	Quote q;
	
	
	public QuoteControllerMOC() {
		c= new Private("Banana Joe", 12345678, "Joe@gmail.com");
		i= new SimpleItem(1, "screwdriver", "en metalpind som kan bruges til at skrue skuer", "Værktøj", 15.95, "Bosh", "Turner 2", 10, 1699, 0.1, "Skrewdriver suplier ApS", 1234, 5, 6, 2);
	}
	
	@Override
	public void createQuote() {
		q = new Quote(1);
	}

	@Override
	public void addCustomer() {
		q.setCustomer(c);
	}

	@Override
	public Customer findCustomer() {
		return c;
	}

	@Override
	public void addItem() {
		q.addOrderLine(new OrderLineItem(i, 1));
	}

	@Override
	public Item findItem() {
		return i;
	}

	@Override
	public Quote confirm() {
		return q;
	}

}
