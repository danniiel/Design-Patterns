package command;

public class ReplaceCommand implements Command{

    private TextEditor editor;
    private String search;       // ← término a buscar (ej: "Mundo")
    private String replaceBy; // ← término nuevo (ej: "Java17")
    private String contentBefore; // ← snapshot completo antes de ejecutar

    public ReplaceCommand(TextEditor editor, String search, String contentBefore) {
        this.editor = editor;
        this.search = search;
        this.replaceBy = contentBefore;
    }

    @Override
    public void execute() {
        contentBefore = editor.getContent(); // guarda snapshot completo
        editor.replace(search, replaceBy);
    }

    @Override
    public void undo() {
        // restaura el snapshot completo — más simple y seguro
        editor.replace(editor.getContent(), contentBefore);
    }
}
