package tui.tuilib;

import java.util.ArrayList;

public class TextChoice <T> {
	
	private String title;
	private TextInput textInput;
	private ArrayList<T> options;
	private Renderer<T> renderer;
	
	public TextChoice(String title, Renderer<T> renderer) {
		this.renderer = renderer;
		this.title = title;
		textInput = new TextInput();
		options = new ArrayList<>();
	}
	
	public void addOption(T o) {
		if (o != null) {
			options.add(o);
		}
	}
	
	public T prompt(boolean cancellable) {
		System.out.println(title);
		if (cancellable) {
			printOption(0, "Cancel");							//print cancel option if cancellable is true
		}
		for (int i = 0; i< options.size(); i++) {				//print all other options
			printOption(i+1, renderer.render(options.get(i)));
		}
		
		int choice = textInput.inputInt("Choose");
		boolean valid = rangeCheck(choice, cancellable);
		T res = null;
		if (valid) {
			if (choice > 0) {
				res = options.get(choice -1);
			}
		}
		else {		//if the entered value was not within the valid range
			System.out.println("Invalid choice, please try again.");
			res = prompt(cancellable);
		}
		return res;
	}
	
	private boolean rangeCheck(int choice, boolean cancellable) {
		int low = 1;
		if (cancellable) {
			low = 0;
		}
		int high = options.size() +1;
		boolean res = choice >= low && choice < high;
		return res;
	}
	
	private void printOption(int index, String optionText) {
		System.out.printf("[%d]\t%s\n", index, optionText);
	}
}
