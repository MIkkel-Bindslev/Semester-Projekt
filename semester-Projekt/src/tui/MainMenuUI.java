package tui;

import model.ComplexItem;
import model.Corporate;
import model.Customer;
import model.CustomerContainer;
import model.Item;
import model.ItemContainer;
import model.LineItem;
import model.Location;
import model.Private;
import model.SimpleItem;
import tui.tuilib.*;

public class MainMenuUI {

	public static void main(String[] args) {
		boolean running = true;
		while (running) {
			mainMenuPrompt();
		}
	}

	private static void mainMenuPrompt() {
		TextChoice<String> tc = new TextChoice<String>("Vestbjerg Byggecenter", new StringRenderer());
		tc.addOption("Order menu");
		tc.addOption("Item menu");
		tc.addOption("Generate test data");
		String choice = tc.prompt(false);
		switch (choice) {
		case "Order menu":
			new OrderUI();
			break;
		case "Generate test data":
			generateTestData();
			System.out.println("Successfully generated test data");
			break;
		case "Item menu":
			new ItemUI();
			break;
		default:
		}
	}

	private static void generateTestData() {
		Item i = new SimpleItem(1, "skruetrækker",
				"en metalpind med et håndtag som kan bruges til at skrue skruer i og ud af skruehuller", "Værktøj",
				15.95, "Bosh", "Turner 2", 10, 1699, 0.1, "Skrewdriver suplier ApS", 1234, 5, Location.DIY, 6, 2);
		// the following items (i1-i12) are generated using chatGPT
		Item i1 = new SimpleItem(2, "hammer",
				"En robust hammer med stålhoved og ergonomisk håndtag til almindeligt byggearbejde", "Værktøj", 89.95,
				"Makita", "Hammer Pro 500", 55.00, 99.95, 0.15, "Nordic Tools ApS", 1235, 12, Location.DIY, 4, 1);
		Item i2 = new SimpleItem(3, "målebånd", "Et fleksibelt målebånd på fem meter med tydelig måleskala",
				"Måleudstyr", 49.95, "Stanley", "PowerLock 5M", 28.00, 59.95, 0.10, "BygPartner Danmark", 1236, 20,
				Location.DIY, 3, 4);
		Item i3 = new SimpleItem(4, "vaterpas", "Et aluminiumsvaterpas med tre libeller til præcis opmåling",
				"Måleudstyr", 119.95, "Hultafors", "V 600", 72.00, 139.95, 0.12, "Håndværk Engros A/S", 1237, 8,
				Location.DIY, 3, 2);
		Item i4 = new SimpleItem(5, "boremaskine",
				"En ledningsfri boremaskine med justerbart moment og genopladeligt batteri", "Elværktøj", 699.95,
				"DeWalt", "DCD771", 430.00, 799.95, 0.18, "Elværktøj Nordic ApS", 1238, 6, Location.DIY, 8, 1);
		Item i5 = new SimpleItem(6, "bitsæt", "Et sæt med forskellige bits til skruemaskiner og håndskruetrækkere",
				"Værktøj", 79.95, "Milwaukee", "Shockwave 32", 45.00, 99.95, 0.15, "Pro Tool Supply", 1239, 18,
				Location.DIY, 6, 3);
		Item i6 = new SimpleItem(7, "arbejdshandsker",
				"Slidstærke arbejdshandsker med ekstra beskyttelse på håndfladerne", "Sikkerhedsudstyr", 39.95,
				"Mascot", "Grip Flex", 22.00, 49.95, 0.10, "Sikkerhed Danmark ApS", 1240, 30, Location.DIY, 2, 5);
		Item i7 = new SimpleItem(8, "sikkerhedsbriller",
				"Beskyttelsesbriller med klare linser til arbejde i værkstedet", "Sikkerhedsudstyr", 29.95, "Uvex",
				"Pheos", 15.00, 39.95, 0.08, "Arbejdssikring A/S", 1241, 25, Location.DIY, 2, 6);
		Item i8 = new SimpleItem(9, "forlængerledning", "En femten meter lang forlængerledning med jordforbindelse",
				"Elektrisk udstyr", 149.95, "Brennenstuhl", "Garant 15M", 90.00, 179.95, 0.12, "Elgrossisten Nord",
				1242, 10, Location.DIY, 9, 2);
		Item i9 = new SimpleItem(10, "LED-arbejdslampe",
				"En kraftig LED-lampe til arbejdsområder med justerbar lysretning", "Belysning", 249.95, "Philips",
				"WorkLight 20W", 155.00, 299.95, 0.15, "Lys & El ApS", 1243, 7, Location.DIY, 10, 1);
		Item i10 = new SimpleItem(11, "tommestok", "En sammenklappelig tommestok i træ med tydelig centimeterinddeling",
				"Måleudstyr", 34.95, "Hultafors", "Classic 2M", 18.00, 44.95, 0.10, "BygPartner Danmark", 1244, 22,
				Location.DIY, 3, 3);
		Item i11 = new SimpleItem(12, "vinkelsliber", "En elektrisk vinkelsliber til skæring og slibning af metal",
				"Elværktøj", 549.95, "Bosch", "PWS 850", 335.00, 649.95, 0.18, "Maskinhandel Danmark", 1245, 4,
				Location.DIY, 8, 3);
		Item i12 = new SimpleItem(13, "savklinge", "En udskiftelig savklinge til træ med præcise og holdbare tænder",
				"Tilbehør", 69.95, "Makita", "B-08361", 39.00, 84.95, 0.12, "Nordic Tools ApS", 1246, 14, Location.DIY,
				7, 2);

		Item i13 = new ComplexItem(14, "målepakke", "En kasse med forskelligt måleudstyr til enhver situation",
				"Måleudstyr", 219.95);
		ComplexItem ci = (ComplexItem) i13;
		ci.addLineItem(i2, 1);
		ci.addLineItem(i3, 1);
		ci.addLineItem(i10, 1);

		Customer c = new Private("Banana Joe", 12345678, "Joe@gmail.com");
		Customer c1 = new Corporate("joe mama", 23456781, "mama@gmail.com", 123, "Your house");
		Customer c2 = new Private("monkey boy jakob", 85826733, "MBJ@gmail.com");

		ItemContainer ic = ItemContainer.getInstance();
		ic.addItem(i);
		ic.addItem(i1);
		ic.addItem(i2);
		ic.addItem(i3);
		ic.addItem(i4);
		ic.addItem(i5);
		ic.addItem(i6);
		ic.addItem(i7);
		ic.addItem(i8);
		ic.addItem(i9);
		ic.addItem(i10);
		ic.addItem(i11);
		ic.addItem(i12);
		ic.addItem(i13);

		CustomerContainer cc = CustomerContainer.getInstance();
		cc.addCustomer(c);
		cc.addCustomer(c1);
		cc.addCustomer(c2);
	}

}
