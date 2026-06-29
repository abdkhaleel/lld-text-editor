package text.command;

import text.document.TextDocument;

public class BoldTextCommand implements TextCommand {
	private final TextDocument document;
    private final int start;
    private final int end;
    private String originalText;
    private final int prevCursor;
    private final int prevSelStart;
    private final int prevSelEnd;

    public BoldTextCommand(TextDocument document, int start, int end) {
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
		originalText = document.getContent().substring(start, end);
		String bolded = "**" + originalText + "**";
		document.replace(start, end, bolded);
	}

	@Override
	public void undo() {
		// TODO Auto-generated method stub
		int boldedLength = originalText.length() + 4;
		document.replace(start, start + boldedLength, originalText);
		document.setCursorPosition(prevCursor);
		document.setSelection(prevSelStart, prevSelEnd);
	}

}
