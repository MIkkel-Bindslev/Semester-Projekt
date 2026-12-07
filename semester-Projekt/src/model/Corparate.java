package model;

public class Corparate extends Customer {
	private int cvr;
	private String adress;
	
	
	public Corparate(String name, int phone, String email, int cvr, String adress) {
		super(name, phone, email);
		this.cvr = cvr;
		this.adress = adress;
	}
	public int getCvr() {
		return cvr;
	}
	public void setCvr(int cvr) {
		this.cvr = cvr;
	}
	public String getAdress() {
		return adress;
	}
	public void setAdress(String adress) {
		this.adress = adress;
	}
	
	
	
}
