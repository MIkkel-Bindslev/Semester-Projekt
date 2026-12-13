package model;

import java.util.ArrayList;

public class ComplexItem extends Item {
	private ArrayList<LineItem> lineItems;

	public ComplexItem(int id, String name, String description, String category, double sPrice) {
		super(id, name, description, category, sPrice);
		lineItems = new ArrayList<>();
	}
	
	public ArrayList<LineItem> getLineItems() {
		return new ArrayList<LineItem>(lineItems);
	}
	
	public void addLineItem(Item i, int quantity) {
		lineItems.add(new LineItem(i,quantity));
	}
	
	
}
