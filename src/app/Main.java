package app;
import text.editor.TextEditorFacade;
public class Main {
	public static void main(String[] args) {
        TextEditorFacade editor = new TextEditorFacade();

        // 1. Type some text
        editor.type("Hello world");
        System.out.println("After typing:      " + editor.getContent());

        // 2. Select "world" and bold it
        editor.select(6, 11);
        editor.bold();
        System.out.println("After bold:        " + editor.getContent());

        // 3. Undo the bold
        editor.undo();
        System.out.println("After undo bold:   " + editor.getContent());

        // 4. Redo the bold
        editor.redo();
        System.out.println("After redo bold:   " + editor.getContent());

        // 5. Take a snapshot, then type more
        editor.snapshot();
        editor.type("!!!");
        System.out.println("After typing more: " + editor.getContent());

        // 6. Rollback to snapshot
        editor.rollback();
        System.out.println("After rollback:    " + editor.getContent());

        // 7. Undo the original bold again
        editor.undo();
        System.out.println("Final undo:        " + editor.getContent());
    }
}
