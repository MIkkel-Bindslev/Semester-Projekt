package tui;

import controller.QuoteController;
import controller.QuoteIf;
import model.Customer;
import model.OrderLineItem;
import tui.tuilib.*;

public class OrderUI {
	//TODO change to non-MOC controller
	private QuoteIf qif = new QuoteController();
	private PrintUI pui = new PrintUI();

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
					pui.printQuote(qif.confirm());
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
			pui.printCustomer(c);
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
			pui.printOrderLineItem(oli);
			pui.printBorder();
		}
		else {
			System.out.println("No item with a matching id could be found");
		}
		return res;
	}
	

}
