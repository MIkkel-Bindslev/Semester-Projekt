package model;

import java.util.HashMap;

public class QuoteContainer {
	private static int NextQuoteNr;
	private static QuoteContainer instance;
	private HashMap<Integer, Quote> quotes;
	
	public static QuoteContainer getIntance() {
		if (instance == null) {
			instance = new QuoteContainer();
		}
		return instance;
	}
	
	private QuoteContainer() {
		quotes = new HashMap<>();
		NextQuoteNr = 1;
	}
	
		public void addQuote (Quote quote) {
		quotes.put(NextQuoteNr, quote);
		NextQuoteNr++;
		}
	
	
		
		
		
		
	}
	
}
