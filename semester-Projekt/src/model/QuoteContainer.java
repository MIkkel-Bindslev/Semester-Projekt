package model;

import java.util.HashMap;

public class QuoteContainer {
	private static int nextQuoteNr;
	private static QuoteContainer instance;
	private HashMap<Integer, Quote> quotes;
	
	public static QuoteContainer getInstance() {
		if (instance == null) {
			instance = new QuoteContainer();
		}
		return instance;
	}
	
	private QuoteContainer() {
		quotes = new HashMap<>();
		nextQuoteNr = 1;
	}
	
		public void addQuote (Quote quote) {
		quotes.put(nextQuoteNr, quote);
		nextQuoteNr++;
		}
	
	public static int getNextQuoteNr() {
		return nextQuoteNr;
		
	}
		
		
		
		
	}
	

