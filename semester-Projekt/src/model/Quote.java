package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Quote {
	private int quoterNr;
	private Customer customer;
	private ArrayList<OrderLineItem> orderLines;
	private double itemTotel;
	private double discount;
	private LocalDate date;
	private LocalDate experationDate;
	
	public Quote(int quoterNr, double itemTotel, double discount) {
		super();
		this.quoterNr = quoterNr;
		this.orderLines = new ArrayList<>();
		this.itemTotel = itemTotel;
		this.discount = discount;
		date = LocalDate.now();
		experationDate = date.plusWeeks(1);
		
	}
	
	public int getQuoterNr() {
		return quoterNr;
	}
	public void setQuoterNr(int quoterNr) {
		this.quoterNr = quoterNr;
	}
	public Customer getCustomer() {
		return customer;
	}
	
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public ArrayList<OrderLineItem> getOrderLines() {
		return orderLines;
	}
	public void setOrderLines(ArrayList<OrderLineItem> orderLines) {
		this.orderLines = orderLines;
	}
	public double getItemTotel() {
		return itemTotel;
	}
	public void setItemTotel(double itemTotel) {
		this.itemTotel = itemTotel;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public LocalDate getDate() {
		return date;
	}
	public LocalDate getExperationDate() {
		return experationDate;
	}
	public void addOrderLine(OrderLineItem orderLine) {
		orderLines.add(orderLine);
		
	}
	
}
