package tui;

import controller.QuoteControllerMOC;
import controller.QuoteIf;
import model.Customer;
import tui.tuilib.*;

public class OrderUI {

	private QuoteIf qif = new QuoteControllerMOC();

	public OrderUI() {
		try {
		qif.createQuote();
		System.out.println("You can always cancel the quote and return to main menu by typing cancel");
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
				qif.confirm();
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
			printCustomer();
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
		Customer c = qif.addCustomer(id, quantity);
		if (c != null) {
			res = true;
			printCustomer();
		}
		else {
			System.out.println("No customer with a matching phone number could be found");
		}
		return res;
	}
	}
	
	private void printCustomer() {
		
	}
	
	private void printItem() {
		
	}
	
	private void printQuote() {
		
	}

}
