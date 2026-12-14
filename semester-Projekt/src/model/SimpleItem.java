package model;

public class SimpleItem extends Item {
	private String manufacturer;
	private String model;
	private double cPrice;
	private double rrp;
	private double trAll;
	private String supplier;
	private int sku;
	private int stockQuantity;
	private Location location;
	private int aisle;
	private int shelf;

	public SimpleItem(int id, String name, String discription, String category, double sPrice, String manufacturer,
			String model, double cPrice, double rrp, double trAll, String supplier, int sku, int stockQuantity,
			Location location, int aisle, int shelf) {
		super(id, name, discription, category, sPrice);
		this.manufacturer = manufacturer;
		this.model = model;
		this.cPrice = cPrice;
		this.rrp = rrp;
		this.trAll = trAll;
		this.supplier = supplier;
		this.sku = sku;
		this.stockQuantity = stockQuantity;
		this.location = location;
		this.aisle = aisle;
		this.shelf = shelf;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public double getcPrice() {
		return cPrice;
	}

	public void setcPrice(double cPrice) {
		this.cPrice = cPrice;
	}

	public double getRrp() {
		return rrp;
	}

	public void setRrp(double rrp) {
		this.rrp = rrp;
	}

	public double getTrAll() {
		return trAll;
	}

	public void setTrAll(double trAll) {
		this.trAll = trAll;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public int getSku() {
		return sku;
	}

	public void setSku(int sku) {
		this.sku = sku;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public int getAisle() {
		return aisle;
	}

	public void setAisle(int aisle) {
		this.aisle = aisle;
	}

	public int getShelf() {
		return shelf;
	}

	public void setShelf(int shelf) {
		this.shelf = shelf;
	}

}
