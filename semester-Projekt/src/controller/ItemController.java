package controller;

import model.Item;
import model.ItemContainer;


public class ItemController {
	
	public Item findItem(int id) {
		return ItemContainer.getInstance().findItem(id);

}
}