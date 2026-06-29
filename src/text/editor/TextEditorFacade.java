package text.editor;
import text.document.*;
import text.command.*;

public class TextEditorFacade {
	private final TextDocument document;
	private final TextEditor editor;
	private final TextEditorHistory history;
	
	public TextEditorFacade() {
        this.document = new TextDocument();
        this.editor = new TextEditor();
        this.history = new TextEditorHistory(document);
    }
	
	public void type(String text) {
		int selStart = document.getSelectionStart();
		int selEnd = document.getSelectionEnd();
		if(selStart != selEnd) {
			editor.executeCommand(new DeleteTextCommand(document, selStart, selEnd));
		}
		int pos = document.getCursorPosition();
		editor.executeCommand(new InsertTextCommand(document, pos, text));
	}
	
	public void bold() {
		int start = document.getSelectionStart();
		int end = document.getSelectionEnd();
		if(start != end) {
			editor.executeCommand(new BoldTextCommand(document, start, end));
		}
	}
	
	public void undo() {
		editor.undo();
	}
	
	public void redo() {
		editor.redo();
	}
	
	public void snapshot() {
		history.saveSnapshot();
	}
	
	public void rollback() {
		history.rollbackToSnapshot();
	}
	
	public void select(int start, int end) {
		document.setSelection(start, end);
		document.setCursorPosition(end);
	}
	
	public String getContent() {
		return document.getContent().toString();
	}
	
	public boolean canUndo() {
		return editor.canUndo();
	}
	
	public boolean canRedo() {
		return editor.canRedo();
	}
}
