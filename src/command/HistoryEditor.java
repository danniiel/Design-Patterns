package command;

import java.util.Stack;

public class HistoryEditor {
    private Stack<Command> record = new Stack<>();

    public void execute(Command command) {
        command.execute();
        record.push(command);
    }

    public void undo() {
        if (!record.isEmpty()) {
            record.pop().undo();
        }
    }
}
