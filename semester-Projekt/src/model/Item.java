package model;

public abstract class Item {
	
	private int id;
	private String name;
	private String discription;
	private String category;
	private double sPrice;
	
	public Item(int id, String name, String discription, String category, double sPrice) {
		super();
		this.id = id;
		this.name = name;
		this.discription = discription;
		this.category = category;
		this.sPrice = sPrice;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDiscription() {
		return discription;
	}

	public void setDiscription(String discription) {
		this.discription = discription;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getsPrice() {
		return sPrice;
	}

	public void setsPrice(double sPrice) {
		this.sPrice = sPrice;
	}
	
	
}
