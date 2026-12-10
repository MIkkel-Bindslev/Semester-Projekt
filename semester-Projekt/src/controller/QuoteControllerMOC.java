package controller;

import model.Corporate;
import model.Customer;
import model.Item;
import model.LineItem;
import model.OrderLineItem;
import model.Private;
import model.Quote;
import model.SimpleItem;
import tui.tuilib.StringRenderer;
import tui.tuilib.TextChoice;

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
	public Customer addCustomer(int phone) {
		q.setCustomer(c);
		return c;
	}

	
	@Override
	public OrderLineItem addItem(int id, int quantity) {
		OrderLineItem oli = new OrderLineItem(i, quantity);
		q.addOrderLine(oli);
		return oli;
	}

	public Quote getQuote() {
		return q;
	}
	

	@Override
	public Quote confirm() {
		q.confirm();
		return q;
	}

	
}
