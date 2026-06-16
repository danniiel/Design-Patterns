package command;

public class CommandWrite implements Command{

    private TextEditor editor;
    private String text;
    private int lengthBefore; // ← guarda cuántos chars había antes

    public CommandWrite(TextEditor editor, String text) {
        this.editor = editor;
        this.text = text;
    }

    @Override
    public void execute() {
        lengthBefore = editor.getContent().length(); // guarda antes
        editor.write(text);
    }

    @Override
    public void undo() {
        // borra exactamente lo que se escribió
        editor.deleteLatest(editor.getContent().length() - lengthBefore);
    }
}
