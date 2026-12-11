package tui;

import model.Corporate;
import model.Customer;
import model.Item;
import model.OrderLineItem;
import model.Quote;

public class PrintUI {
	
	public void printCustomer(Customer c) {
		printBorder();
		System.out.printf("Name: %s\t Phone: %d\t Email: %s", c.getName(), c.getPhone(), c.getEmail());
		if (c instanceof Corporate) {
			Corporate cc = (Corporate) c;
			System.out.printf("\t CVR: %d\t Adress: %s", cc.getCvr(), cc.getAdress());
		}
		System.out.println();
		printBorder();
	}
	
	public void printOrderLineItem(OrderLineItem oli) {
		Item i = oli.getItem();
		printBorder();
		System.out.printf("Name: %s\n Description: %s\n Price: %.2f\n Quantity: %d\n", i.getName(), i.getDiscription(), i.getsPrice(), oli.getQuantity());
	}
	
	public void printQuote(Quote q) {
		printBorder();
		System.out.println("Quote nr: " + q.getquoteNr());
		System.out.printf("Item total: %.2f \n Discount: %.2f\n Total: %.2f\n", q.getItemTotal(), q.getDiscount(), (q.getItemTotal() - q.getItemTotal() * q.getDiscount()));
		for (OrderLineItem oli : q.getOrderLines()) {
			printOrderLineItem(oli);
		}
		printBorder();
		}
	
	public void printBorder() {
		System.out.println("----------");
	}

}
