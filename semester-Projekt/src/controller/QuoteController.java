package controller;

import model.Customer;
import model.Item;
import model.OrderLineItem;
import model.Quote;
import model.QuoteContainer;

public class QuoteController implements QuoteIf {
	private Quote quote;

	@Override
	public void createQuote() {
		quote = new Quote(QuoteContainer.getNextQuoteNr());
		
		
		
	}

	@Override
	public void addCustomer(int phone) {
		CustomerController customerController = new CustomerController();
		boolean running = true;
		while(running) {
			Customer c = customerController.findCustomer(phone);
			if(c != null) {
				quote.setCustomer(c); 
				
			}
		}
		
	}

	@Override
	public void addItem(int id, int quantity) {
		ItemController ic = new ItemController();
		boolean running = true;
		while(running) {
			Item i = ic.findItem(id);
			if (i != null) {
				quote.addOrderLine(new OrderLineItem(i, quantity));
			}
			
		}
		
	}


	@Override
	public Quote confirm() {
		if(quote == null || quote.getCustomer() == null) {
			return null;
			}
		QuoteContainer.getInstance().addQuote(quote);
		return quote;
	}
	
	
	
	

}
