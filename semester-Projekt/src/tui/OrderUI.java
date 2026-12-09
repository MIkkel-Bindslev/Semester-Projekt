package tui;

import controller.QuoteController;
import controller.QuoteControllerMOC;
import controller.QuoteIf;
import model.Customer;
import model.Item;
import model.OrderLineItem;
import model.Quote;
import tui.tuilib.*;

public class OrderUI {

	private QuoteIf qif = new QuoteControllerMOC();

	public OrderUI() {
		boolean running = true;
		while (running) {
			TextChoice<String> tc = new TextChoice<>("Order", new StringRenderer());
			tc.addOption("Generate quote");
			//more options
			switch (tc.prompt(true)) {
			case "Generate quote":
				generateQuote();
				break;
			case null:
				running = false;
				break;
			default:
			}
		}
		
		
	}
	
	private void generateQuote() {
		try {
			qif.createQuote();
			System.out.println("You can always cancel the quote and return to order menu by typing cancel");
			boolean found = false;
			while (!found) {
				found = addCustomer();
			}
			boolean confirmed = false;
			boolean addedItem = false;
			while (!confirmed) {
				TextChoice<String> tc = new TextChoice<>("Add item" , new StringRenderer());
				tc.addOption("Add item");
				if (addedItem) {
					tc.addOption("Confirm quote");
				}
				switch (tc.prompt(true)) {
				case "add item":
					addedItem = addItem();
					break;
				case "confirm":
					printQuote(qif.confirm());
					confirmed = true;
					break;
				}
			}
			
			
			
			
			}
			catch (RuntimeException r) {
				
			}
	}
	
	private boolean addCustomer() {
		boolean res = false;
		TextInput input = new TextInput();
		System.out.println("Please enter the phone number of the relevant customer");
		int phone = input.inputInt("Phone number");
		Customer c = qif.addCustomer(phone);
		if (c != null) {
			res = true;
			printCustomer(c);
		}
		else {
			System.out.println("No customer with a matching phone number could be found");
		}
		return res;
	}
	
	private boolean addItem() {
		boolean res = false;
		TextInput input = new TextInput();
		System.out.println("Please enter the id of the item you wish to add");
		int id = input.inputInt("Item id");
		System.out.println("Please enter the quantity of the item you wish to add");
		int quantity = input.inputInt("Item quantity");
		OrderLineItem oli = qif.addItem(id, quantity);
		if (oli != null) {
			res = true;
			printOrderLineItem(oli);
		}
		else {
			System.out.println("No item with a matching id could be found");
		}
		return res;
	}
	
	private void printCustomer(Customer c) {
		System.out.println("----------");
		System.out.println("Name: "+ c.getName());
		System.out.println("Phone: "+ c.getPhone());
		System.out.println("Email: "+ c.getEmail());
		//TODO print more if corporate
		System.out.println("----------");
	}
	
	private void printOrderLineItem(OrderLineItem oli) {
		Item i = oli.getItem();
		System.out.println("----------");
		System.out.println("Name: " + i.getName());
		System.out.println("Description: " + i.getDiscription());
		System.out.println("Price: " + i.getsPrice());
		System.out.println("Quantity: " + oli.getQuantity());
		//TODO print more if complex item
		System.out.println("----------");
	}
	
	private void printQuote(Quote q) {
		System.out.println("----------");
		System.out.println("Quote nr: " + q.getquoteNr());
		System.out.println("Discount: " + q.getDiscount());
		System.out.println("Total: " + (q.getItemTotal() - q.getItemTotal() * q.getDiscount()));
		for (OrderLineItem oli : qif.getQuote().getOrderLines()) {
			printOrderLineItem(oli);
		}
		System.out.println("----------");
	}

}
