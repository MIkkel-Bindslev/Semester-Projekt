package tui;

import model.Corporate;
import model.Customer;
import model.Item;
import model.Location;
import model.OrderLineItem;
import model.Quote;
import model.SimpleItem;

public class PrintUI {

	public void printCustomer(Customer c) {
		printBorder();
		System.out.printf("Name: %s\t Phone: %d\t Email: %s", c.getName(), c.getPhone(), c.getEmail());
		if (c instanceof Corporate) {
			Corporate cc = (Corporate) c;
			System.out.printf("\t CVR: %d\t Adress: %s\n", cc.getCvr(), cc.getAdress());
		}
		printBorder();
	}

	public void printOrderLineItem(OrderLineItem oli) {
		Item i = oli.getItem();
		printItem(oli.getItem());
		System.out.printf("Quantity: %d\n", oli.getQuantity());
	}

	public void printItem(Item i) {
		printBorder();
		System.out.printf("ID: %d\nName: %s\nDescription: %s\nPrice: %.2f\n", i.getId(), i.getName(),
				i.getDescription(), i.getsPrice());
	}

	public void printFullItem(SimpleItem i) {
		printItem(i);
		System.out.printf(
				"Manufacturer: %s\nModel: %s\nCost price: "
						+ "%.2f\nRecomended retail price: %.2f\nSupplier discount: %.2f\n"
						+ "Supplier: %s\nSku: %d\nStock quantity: %d\n",
				i.getManufacturer(), i.getModel(), i.getcPrice(), i.getRrp(), i.getTrAll(), i.getSupplier(), i.getSku(),
				i.getStockQuantity());
		switch (i.getLocation()) {
		case Location.DIY:
			System.out.println("Location: DIY");
			break;
		case Location.TIMBER:
			System.out.println("Location: Timber");
			break;
		default:
		}
		System.out.printf("Aisle: %d\n Shelf: %d\n", i.getAisle(), i.getShelf());
		printBorder();
	}

	public void printQuote(Quote q) {
		printBorder();
		System.out.println("Quote nr: " + q.getquoteNr());
		System.out.printf("Item total: %.2f \n Discount: %.2f\n Total: %.2f\n", q.getItemTotal(), q.getDiscount(),
				(q.getItemTotal() - q.getItemTotal() * q.getDiscount()));
		for (OrderLineItem oli : q.getOrderLines()) {
			printOrderLineItem(oli);
		}
		printBorder();
	}

	public void printBorder() {
		System.out.println("----------");
	}

}
