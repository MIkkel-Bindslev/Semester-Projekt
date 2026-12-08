package model;

import java.util.HashMap;

public class ItemContainer {
	private static ItemContainer instance;
	private HashMap<Integer, Item> items;
	
	public static ItemContainer getIntance() {
		if (instance == null) {
			instance = new ItemContainer();
		}
		return instance;
	}
	
	private ItemContainer() {
		items = new HashMap<>();
	}
	
	public void addItem(Item item) {
		items.put(item.getId(), item);
	}
	
	public Item findItem(int id) {
		
		return items.get(id);
		
	}
	

}
