package command;

public class main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        HistoryEditor record = new HistoryEditor();

        record.execute(new CommandWrite(editor, "Hola "));
        record.execute(new CommandWrite(editor, "Mundo"));
        record.execute(new ReplaceCommand(editor, "Mundo", "Java"));
        record.execute(new DeleteCommand(editor, 4));

        record.undo(); // deshace el borrar
        record.undo(); // deshace el reemplazar
        record.undo(); // deshace el segundo escribir
    }
}
