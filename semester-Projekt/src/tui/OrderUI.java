package tui;

import controller.QuoteController;
import controller.QuoteControllerMOC;
import controller.QuoteIf;
import model.ComplexItem;
import model.Corporate;
import model.Customer;
import model.Item;
import model.LineItem;
import model.OrderLineItem;
import model.Quote;
import tui.tuilib.*;

public class OrderUI {
	//TODO change to non-MOC controller
	private QuoteIf qif = new QuoteController();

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
				case "Add item":
					addedItem = addItem();
					break;
				case "Confirm quote":
					tc = new TextChoice<>("Delivery or Pickup?" , new StringRenderer());
					tc.addOption("Delivery");
					tc.addOption("Pickup");
					switch (tc.prompt(false)) {
					case "Pickup":
						qif.getQuote().setDiscount(qif.getQuote().getDiscount() + 0.05); //add pickup discount
						break;
						default:
					}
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
			printBorder();
		}
		else {
			System.out.println("No item with a matching id could be found");
		}
		return res;
	}
	
	private void printCustomer(Customer c) {
		printBorder();
		System.out.printf("Name: %s\t Phone: %d\t Email: %s", c.getName(), c.getPhone(), c.getEmail());
		if (c instanceof Corporate) {
			Corporate cc = (Corporate) c;
			System.out.printf("\t CVR: %d\t Adress: %s", cc.getCvr(), cc.getAdress());
		}
		System.out.println();
		printBorder();
	}
	
	private void printOrderLineItem(OrderLineItem oli) {
		Item i = oli.getItem();
		printBorder();
		System.out.printf("Name: %s\n Description: %s\n Price: %.2f\n Quantity: %d\n", i.getName(), i.getDiscription(), i.getsPrice(), oli.getQuantity());
	}
	
	private void printQuote(Quote q) {
		printBorder();
		System.out.println("Quote nr: " + q.getquoteNr());
		System.out.printf("Item total: %.2f \n Discount: %.2f\n Total: %.2f\n", q.getItemTotal(), q.getDiscount(), (q.getItemTotal() - q.getItemTotal() * q.getDiscount()));
		for (OrderLineItem oli : qif.getQuote().getOrderLines()) {
			printOrderLineItem(oli);
		}
		printBorder();
		}
	
	private void printBorder() {
		System.out.println("----------");
	}

}
