package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Quote {
	private int quoteNr;
	private Customer customer;
	private ArrayList<OrderLineItem> orderLines;
	private double itemTotal;
	private double discount;
	private LocalDate date;
	private LocalDate experationDate;

	public Quote(int quoteNr) {
		super();
		this.quoteNr = quoteNr;
		this.orderLines = new ArrayList<>();
		date = LocalDate.now();
		experationDate = date.plusWeeks(1);

	}

	public void confirm() {
		for (OrderLineItem li : orderLines) {
			itemTotal += li.getItem().getsPrice() * li.getQuantity();
		}
		if (itemTotal >= 50000) {
			discount += 0.05; // add quantity discount
		}
		if (customer instanceof Corporate) {
			discount += 0.1; // add corporate discount
		}
	}

	public int getquoteNr() {
		return quoteNr;
	}

	public void setquoteNr(int quoteNr) {
		this.quoteNr = quoteNr;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public ArrayList<OrderLineItem> getOrderLines() {
		return new ArrayList<OrderLineItem>(orderLines);
	}

	public void setOrderLines(ArrayList<OrderLineItem> orderLines) {
		this.orderLines = orderLines;
	}

	public double getItemTotal() {
		return itemTotal;
	}

	public void setItemTotal(double itemTotal) {
		this.itemTotal = itemTotal;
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
