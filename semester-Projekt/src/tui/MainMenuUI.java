package tui;

import tui.tuilib.*;

public class MainMenuUI {
	
	public static void main(String[] args) {
		boolean running = true;
		while(running) {
			mainMenuPrompt();
		}
	}

	private static void mainMenuPrompt() {
		TextChoice<String> tc = new TextChoice<String>("Vestbjerg Byggecenter", new StringRenderer());
		tc.addOption("Order menu");
		String choice = tc.prompt(false);
		switch (choice) {
		case "Order menu":
			new OrderUI();
			break;
			default:
		}
	}
	
	
}
