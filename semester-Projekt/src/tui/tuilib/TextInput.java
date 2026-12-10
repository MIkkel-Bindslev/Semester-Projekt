package tui.tuilib;

import java.util.Scanner;

public class TextInput {

	private Scanner scanner;

	public TextInput() {
		scanner = new Scanner(System.in);
	}

	public void prompt(String prompt) {
		System.out.print(prompt + ": ");
	}

	public String inputString(String prompt) {
		prompt(prompt);
		String res = scanner.nextLine();
		System.out.println();
		return res;
	}

	public int inputInt(String prompt) throws RuntimeException {
		boolean valid = false;
		int res = 0;
		while (!valid) {
			prompt(prompt);
			if (scanner.hasNextInt()) {
				res = scanner.nextInt();
				if (res >= 0) {
					valid = true;
				}
			} 
			else if (scanner.next().equalsIgnoreCase("cancel")) {
				throw new RuntimeException();
			}
			if (!valid) {
				System.out.println("Input must be a positive whole number");
			}
			scanner.nextLine();
			System.out.println();
		}
		return res;
	}

	public double inputDouble(String prompt) {
		boolean valid = false;
		double res = 0;
		while (!valid) {
			prompt(prompt);
			if (scanner.hasNextDouble()) {
				res = scanner.nextDouble();
				valid = true;
			} else {
				System.out.println("Input must be a number");
			}
			scanner.nextLine();
			System.out.println();
		}
		return res;
	}

	public boolean inputBoolean(String prompt) {
		boolean res = false;
		boolean valid = false;
		while (!valid) {
			String input = inputString(prompt + " (y/n)");
			switch (input.toLowerCase()) {
			case "y":
			case "yes":
				valid = true;
				res = true;
				break;
			case "n":
			case "no":
				valid = true;
				res = false;
				break;
			default:
				System.out.println("Not a valid input (" + input + ")");
			}
		}
		return res;
	}
	
}
