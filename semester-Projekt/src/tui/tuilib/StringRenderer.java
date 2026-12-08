package tui.tuilib;

public class StringRenderer implements Renderer<String> {

	@Override
	public String render(String o) {
		return o.toString();
	}

}
