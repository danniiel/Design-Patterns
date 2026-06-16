package command;

public class DeleteCommand implements Command{

    private TextEditor editor;
    private int textLength;
    private String textBefore; // ← guarda cuántos chars había antes

    public DeleteCommand(TextEditor editor, int textLength) {
        this.editor = editor;
        this.textLength = textLength;
    }

    @Override
    public void execute() {
        textBefore = editor.getContent(); // guarda antes
        editor.deleteLatest(textLength);

    }

    @Override
    public void undo() {
        editor.write(textBefore);
    }
}
