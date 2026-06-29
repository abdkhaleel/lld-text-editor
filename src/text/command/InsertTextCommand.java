package text.command;

import text.document.TextDocument;

public class InsertTextCommand implements TextCommand {
	private final TextDocument document;
    private final int position;
    private final String text;
    private final int prevCursor;
    private final int prevSelStart;
    private final int prevSelEnd;
    
    public InsertTextCommand(TextDocument document, int position, String text) {
    	this.document = document;
    	this.position = position;
    	this.text = text;
    	this.prevCursor = document.getCursorPosition();
    	this.prevSelStart = document.getSelectionStart();
    	this.prevSelEnd = document.getSelectionEnd();
    }
	
	@Override
	public void execute() {
		// TODO Auto-generated method stub
		document.insert(position, text);
	}

	@Override
	public void undo() {
		// TODO Auto-generated method stub
		document.delete(position, position + text.length());
		document.setCursorPosition(prevCursor);
		document.setSelection(prevSelStart, prevSelEnd);
	}

}
