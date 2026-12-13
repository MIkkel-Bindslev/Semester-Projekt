package controller;

import model.ComplexItem;
import model.Item;
import model.ItemContainer;
import model.Location;
import model.SimpleItem;

public class ItemController {

	private ComplexItem complexItem;
	
	
	public Item findItem(int id) {
		return ItemContainer.getInstance().findItem(id);

	}
	
	public void createSimpleItem(String name, String discription, String category, double sPrice, String manufacturer,
			String model, double cPrice, double rrp, double trAll, String supplier, int sku, int stockQuantity,
			Location location, int aisle, int shelf) {
		SimpleItem si = new SimpleItem(ItemContainer.getNextIdNr(), name, discription, category, sPrice, manufacturer, model, cPrice, rrp, trAll, supplier, sku, stockQuantity, location, aisle, shelf);
		ItemContainer.getInstance().addItem(si);
	}
	
	
	public void createComplexItem(String name, String description, String category, double sPrice) {
		complexItem = new ComplexItem(ItemContainer.getNextIdNr(), name, description, category, sPrice);
		
	}

	public void deleteItem(int id) {
		ItemContainer.getInstance().deleteItem(id);
		
	}
	
	public void confirmComplexItem() {
		ItemContainer.getInstance().addItem(complexItem);
		complexItem=null;
	}
	
	public ComplexItem getComplexItem() {
		return complexItem;
	}
	
	
}


