package text.command;

import text.document.TextDocument;

public class DeleteTextCommand implements TextCommand {
	private final TextDocument document;
    private final int start;
    private final int end;
    private String deletedText;
    private final int prevCursor;
    private final int prevSelStart;
    private final int prevSelEnd;
	
    
	
	public DeleteTextCommand(TextDocument document, int start, int end) {
		super();
		this.document = document;
		this.start = start;
		this.end = end;
		this.prevCursor = document.getCursorPosition();
		this.prevSelStart = document.getSelectionStart();
		this.prevSelEnd = document.getSelectionEnd();
	}

	@Override
	public void execute() {
		// TODO Auto-generated method stub
		deletedText = document.getContent().substring(start, end);
		document.delete(start, end);
	}

	@Override
	public void undo() {
		// TODO Auto-generated method stub
		document.insert(start, deletedText);
		document.setCursorPosition(prevCursor);
		document.setSelection(prevSelStart, prevSelEnd);
	}

}
