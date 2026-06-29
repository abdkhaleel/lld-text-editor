package text.editor;
import java.util.*;
import text.command.*;

public class TextEditor {
	private final Deque<TextCommand> undoStack = new ArrayDeque<>();
    private final Deque<TextCommand> redoStack = new ArrayDeque<>();
    
    public void executeCommand(TextCommand command) {
    	command.execute();
    	undoStack.push(command);
    	redoStack.clear();
    }
    
    public void undo() {
    	if(!undoStack.isEmpty()) {
    		TextCommand command = undoStack.pop();
    		command.undo();
    		redoStack.push(command);
    	}
    }
    
    public void redo() {
    	if(!redoStack.isEmpty()) {
    		TextCommand command = redoStack.pop();
    		command.execute();
    		undoStack.push(command);
    	}
    }
    
    public boolean canUndo() {
    	return !undoStack.isEmpty();
    }
    
    public boolean canRedo() {
    	return !redoStack.isEmpty();
    }
}
