package text.editor;
import text.document.*;
import java.util.*;

public class TextEditorHistory {
	private final TextDocument document;
	private final Deque<TextMemento> mementos;
	
	public TextEditorHistory(TextDocument document) {
		this.document = document;
		this.mementos = new ArrayDeque<>();
	}
	
	public void saveSnapshot() {
		mementos.push(document.save());
	}
	
	public void rollbackToSnapshot() {
		if(!mementos.isEmpty()) {
			document.restore(mementos.pop());
		}
	}
}
