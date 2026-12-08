package controller;

import model.ItemContainer;


public class ItemController {
	
	public Item findItem(int id) {
		return ItemContainer.getInstance().findid(id);

}
}