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
	public Customer addCustomer(int phone) {
		Customer res = null;
		CustomerController customerController = new CustomerController();
		Customer c = customerController.findCustomer(phone);
		boolean running = true;
		while (running) {
			if (c != null) {
				quote.setCustomer(c);
				res = c;
			}
		}
		return res;
	}

	@Override
	public Item addItem(int id, int quantity) {
		Item res = null;
		ItemController ic = new ItemController();
		boolean running = true;
		while (running) {
			Item i = ic.findItem(id);
			if (i != null) {
				quote.addOrderLine(new OrderLineItem(i, quantity));
				res = i;
			}

		}
		return res;
	}

	@Override
	public Quote confirm() {
		if (quote == null || quote.getCustomer() == null) {
			return null;
		}
		QuoteContainer.getInstance().addQuote(quote);
		return quote;

	}

	// For test
	public Quote getQuote() {
		return quote;
	}

}
