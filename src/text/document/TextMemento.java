package text.document;

public final class TextMemento {
	private final String content;
    private final int cursorPosition;
    private final int selectionStart;
    private final int selectionEnd;
	public TextMemento(String content, int cursorPosition, int selectionStart, int selectionEnd) {
		super();
		this.content = content;
		this.cursorPosition = cursorPosition;
		this.selectionStart = selectionStart;
		this.selectionEnd = selectionEnd;
	}
	public String getContent() {
		return content;
	}
	public int getCursorPosition() {
		return cursorPosition;
	}
	public int getSelectionStart() {
		return selectionStart;
	}
	public int getSelectionEnd() {
		return selectionEnd;
	}
    
    
}
