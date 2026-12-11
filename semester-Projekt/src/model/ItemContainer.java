package model;

import java.util.HashMap;

public class ItemContainer {
	private static ItemContainer instance;
	private HashMap<Integer, Item> items;
	
	private static int nextIdNr;
	
	public static ItemContainer getInstance() {
		if (instance == null) {
			instance = new ItemContainer();
		}
		return instance;
	}
	
	private ItemContainer() {
		items = new HashMap<>();
		nextIdNr = 1;
	}
	
	public void addItem(Item item) {
		items.put(item.getId(), item);
	}
	
	public Item findItem(int id) {
		
		return items.get(id);
		
	}
	
	public static int getNextIdNr() {
		return nextIdNr++;
	}
	
	public void deleteItem(int id) {
		items.remove(id);
	}
	
	

	

}
