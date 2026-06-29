package text.document;

public class TextDocument {
	private StringBuilder content;
	private int cursorPosition;
	private int selectionStart;
	private int selectionEnd;	
	
	public TextDocument() {
		content = new StringBuilder();
		cursorPosition = 0;
		selectionStart = 0;
		selectionEnd = 0;
	}
	
	public TextMemento save() {
		return new TextMemento(content.toString(), cursorPosition, selectionStart, selectionEnd);
	}
	
	public void restore(TextMemento memento) {
		content = new StringBuilder(memento.getContent());
		cursorPosition = memento.getCursorPosition();
		selectionStart = memento.getSelectionStart();
		selectionEnd = memento.getSelectionEnd();
	}
	
	public void insert(int position, String text) {
		content.insert(position, text);
		cursorPosition = position + text.length();
		clearSelection();
	}

	private void clearSelection() {
		// TODO Auto-generated method stub
		selectionStart = cursorPosition;
		selectionEnd = cursorPosition;
	}
	
	public void delete(int start, int end) {
		content.delete(start, end);
		cursorPosition = start;
		clearSelection();
	}
	
	public void replace(int start, int end, String text) {
		content.replace(start, end, text);
		cursorPosition = start + text.length();
		clearSelection();
	}

	public StringBuilder getContent() {
		return content;
	}

	public void setContent(StringBuilder content) {
		this.content = content;
	}

	public int getCursorPosition() {
		return cursorPosition;
	}

	public void setCursorPosition(int cursorPosition) {
		this.cursorPosition = cursorPosition;
	}

	public int getSelectionStart() {
		return selectionStart;
	}

	public int getSelectionEnd() {
		return selectionEnd;
	}

	public void setSelection(int start, int end) {
        this.selectionStart = start;
        this.selectionEnd = end;
    }
}
