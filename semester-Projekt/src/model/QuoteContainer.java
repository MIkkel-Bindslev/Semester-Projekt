package model;

import java.util.HashMap;

public class QuoteContainer {
	private static int NextQouteNr;
	private static QuoteContainer instance;
	private HashMap<Integer, Quote> quotes;
	
	public static QuoteContainer getIntance() {
		if (instance == null) {
			instance = new QuoteContainer();
		}
		return instance;
	}
	
	
	
}
