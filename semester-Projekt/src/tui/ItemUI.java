package tui;

import controller.ItemController;
import model.ComplexItem;
import model.Item;
import model.LineItem;
import model.Location;
import model.OrderLineItem;
import model.SimpleItem;
import tui.tuilib.StringRenderer;
import tui.tuilib.TextChoice;
import tui.tuilib.TextInput;

public class ItemUI {

	private PrintUI pui = new PrintUI();

	public ItemUI() {
		//try {
			boolean running = true;
			while (running) {
				TextChoice<String> tc = new TextChoice<>("Item menu", new StringRenderer());
				tc.addOption("Add item");
				tc.addOption("View item");
				tc.addOption("Update item");
				tc.addOption("Delete item");
				switch (tc.prompt(true)) {
				case "Add item":
					addItem();
					break;
				case "View item":
					viewItem();
					break;
				case "Update item":
					updateItem();
					break;
				case "Delete item":
					deleteItem();
					break;
				default:
					running = false;
					break;
				}
			}

		//} catch (RuntimeException e) {
		//}
	}

	private void addItem() {
		ItemController ic = new ItemController();
		try {
			TextInput ti = new TextInput();
			boolean isComplexItem = ti.inputBoolean("should the item be a complex item?");
			String name = ti.inputString("Name");
			String description = ti.inputString("Description");
			String category = ti.inputString("Category");
			Double sPrice = ti.inputDouble("Selling price");
			if (isComplexItem) {
				ic.createComplexItem(name, description, category, sPrice);
				boolean confirmed = false;
				boolean addedItem = false;
				while (!confirmed) {
					TextChoice<String> tc = new TextChoice<>("Add item", new StringRenderer());
					tc.addOption("Add item");
					if (addedItem) {
						tc.addOption("Confirm items");
					}
					switch (tc.prompt(true)) {
					case "Add item":
						addedItem = addLineItem(ic, ti, ic.getComplexItem());
						break;
					case "Confirm items":
						ic.confirmComplexItem();
						confirmed = true;
						System.out.println("Complex item sucessfully created");
						break;
					}
				}
			} else {
				String manufacturer = ti.inputString("Manufacturer");
				String model = ti.inputString("Model");
				Double cPrice = ti.inputDouble("Cost price");
				Double rrp = ti.inputDouble("Recomended retail price");
				Double trAll = ti.inputDouble("Supplier discount");
				String supplier = ti.inputString("Supplier");
				int sku = ti.inputInt("Sku");
				int stockQuantity = ti.inputInt("Stock quantity");
				TextChoice<String> tc = new TextChoice<>("Location", new StringRenderer());
				tc.addOption("Timber");
				tc.addOption("DIY");
				Location location = null;
				switch (tc.prompt(false)) {
				case "Timber":
					location = Location.TIMBER;
					break;
				case "DIY":
					location = Location.DIY;
					break;
				}
				int aisle = ti.inputInt("Aisle");
				int shelf = ti.inputInt("Shelf");
				ic.createSimpleItem(name, description, category, sPrice, manufacturer, model, cPrice, rrp, trAll,
						supplier, sku, stockQuantity, location, aisle, shelf);
				System.out.println("Item sucessfully created");
			}
		} catch (RuntimeException e) {
		}
	}
	
	private boolean addLineItem(ComplexItem ci) {
		Boolean res = false;
		ItemController ic = new ItemController();
		TextInput ti = new TextInput();
		Item i = ic.findItem(ti.inputInt("Item id"));
		int quantity = ti.inputInt("quantity");
		if (i != null) {
			ci.addLineItem(i, quantity);
			res= true;
		}
		return res;
	}

	private void viewItem() {
		Item i = findItem();
		if (i != null) {
		if (i instanceof SimpleItem && new TextInput().inputBoolean("View full item")) {
			pui.printFullItem((SimpleItem)i);
		}
		else if (i instanceof ComplexItem && new TextInput().inputBoolean("View order-lines")) {
			ComplexItem ci = (ComplexItem)i;
			for (LineItem li : ci.getLineItems()) {
				OrderLineItem oli = new OrderLineItem(li.getItem(),li.getQuantity());
				pui.printOrderLineItem(oli);
			}
			pui.printBorder();
		}
		}
	}

	private void updateItem() {
		Item i = findItem();
		TextChoice<String> tc = new TextChoice<>("What do you wish to update?", new StringRenderer());
		tc.addOption("Name");
		tc.addOption("Description");
		tc.addOption("Category");
		tc.addOption("Selling price");
		
		SimpleItem si = null;
		ComplexItem ci = null;
		if (i instanceof ComplexItem) {
			tc.addOption("Items");
			ci = (ComplexItem)i;
		}
		else {
			tc.addOption("Manufacturer");
			tc.addOption("Model");
			tc.addOption("Cost price");
			tc.addOption("Recomended retail price");
			tc.addOption("Supplier discount");
			tc.addOption("sku");
			tc.addOption("Stock quantity");
			tc.addOption("Location");
			tc.addOption("Aisle");
			tc.addOption("Shelf");
			si = (SimpleItem)i;
		}
		TextInput ti = new TextInput();
		switch (tc.prompt(true)) {
		case "Name":
			i.setName(ti.inputString("Name"));
			break;
		case "Description":
			i.setDescription(ti.inputString("Description"));
			break;
		case "Category":
			i.setCategory(ti.inputString("Category"));
			break;
		case "Manufacturer":
			si.setManufacturer((ti.inputString("Manufacturer")));
			break;
		case "Model":
			si.setModel(ti.inputString("Model"));
			break;
		case "Selling price":
			i.setsPrice(ti.inputDouble("Selling price"));
			break;
		case "Cost price":
			si.setcPrice(ti.inputDouble("Cost price"));
			break;
		case "Recomended retail price":
			si.setRrp(ti.inputDouble("Recomended retail price"));
			break;
		case "Supplier discount":
			si.setTrAll(ti.inputDouble("Supplier discount"));
			break;
		case "sku":
			si.setSku(ti.inputInt("Sku"));
			break;
		case "Aisle":
			si.setAisle(ti.inputInt("Aisle"));
			break;
		case "Shelf":
			si.setShelf(ti.inputInt("Shelf"));
			break;
		case "Location":
			tc = new TextChoice<>("Location", new StringRenderer());
			tc.addOption("Timber");
			tc.addOption("DIY");
			switch (tc.prompt(false)) {
			case "Timber":
				si.setLocation(Location.TIMBER);
				break;
			case "DIY":
				si.setLocation(Location.DIY);
				break;
			}
			break;
		case "Items":
			addLineItem(new ItemController(), ti, ci);
			break;
			default:
		}
	}

	private void deleteItem() {
		Item i = findItem();
		if (i != null && new TextInput().inputBoolean("Are you sure you want to delete this item?")) {
			new ItemController().deleteItem(i.getId());
		}
	}

	private Item findItem() {
		try {
			ItemController ic = new ItemController();
			TextInput ti = new TextInput();
			int id = ti.inputInt("Item ID");
			Item foundItem = ic.findItem(id);
			if (foundItem == null) {
				System.out.println("No item with a matching ID could be found");
			} else {
				pui.printItem(foundItem);
				pui.printBorder();
			}
			return foundItem;

		} catch (RuntimeException e) {
			return null;
		}
	}

}
