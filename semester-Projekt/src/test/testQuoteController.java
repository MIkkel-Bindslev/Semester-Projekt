package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.QuoteController;
import model.Customer;
import model.CustomerContainer;
import model.Private;
import model.Quote;

class testQuoteController {

	private QuoteController quoteController;

	@BeforeEach
	void setUp() {
		quoteController = new QuoteController();
		quoteController.createQuote();

	}

	@Test
	void testCreateQuote() {
		assertNotNull(quoteController.getQuote());

	}

	@Test
	void testAddCustomer() {
		Customer c = new Private("Banana Joe", 12345678, "Joe@gmail.com");
		Customer c1 = new Private("joe mama", 23456781, "mama@gmail.com");
		Customer c2 = new Private("monkey boy jakob", 85826733, "MBJ@gmail.com");
		CustomerContainer cc = CustomerContainer.getInstance();
		cc.addCustomer(c);
		cc.addCustomer(c1);
		cc.addCustomer(c2);

		quoteController.addCustomer(12345678);
		
		assertNotNull(quoteController.getQuote().getCustomer());
		assertEquals(quoteController.getQuote().getCustomer(), c);

	}

}

// Arrange

// Assert
