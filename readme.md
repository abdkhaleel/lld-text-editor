## Q5 - Text Editor with Undo/Redo

**Scenario:**
Build a simple in-memory text editor that supports typed commands (bold, insert, delete), the ability to undo and redo those commands, and a single simplified entry point for all editor operations.

**Requirements:**
- Define a `TextCommand` interface with `execute()` and `undo()` methods.
- Implement `InsertTextCommand`, `DeleteTextCommand`, and `BoldTextCommand`. Each command holds a reference to the `TextDocument` (the receiver) and the data needed to reverse the operation.
- The `TextEditor` class acts as the invoker. It holds a `Deque<TextCommand>` for undo history and a `Deque<TextCommand>` for redo history. Calling `executeCommand(cmd)` runs the command and pushes it onto the undo stack. Calling `undo()` pops from the undo stack, calls `cmd.undo()`, and pushes onto the redo stack. Calling `redo()` reverses that.
- Implement a `TextMemento` class that captures the complete state of a `TextDocument` (full text content, cursor position, selection range) as an immutable snapshot. The `TextDocument` has `save(): TextMemento` and `restore(TextMemento m)` methods. A `TextEditorHistory` class (the caretaker) stores a stack of mementos and exposes `saveSnapshot()` and `rollbackToSnapshot()`.
- Create a `TextEditorFacade` class that exposes a simple API - `type(String text)`, `bold()`, `undo()`, `redo()`, `snapshot()`, `rollback()` - and internally coordinates `TextEditor`, `TextDocument`, `TextEditorHistory`, and the command objects. Callers never interact with those subsystem classes directly.

**Patterns Used:**
`Command` · `Memento` · `Facade`
