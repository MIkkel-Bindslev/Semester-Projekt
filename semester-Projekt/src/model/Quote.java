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
}
