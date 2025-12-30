package headfirst.designpatterns.command;

public class MacroCommand implements Command {
    private final Command[] commands;
    public MacroCommand(Command[] commands) { this.commands = commands; }

    @Override public void execute() {
        for (Command c : commands) c.execute();
    }

    @Override public void undo() {
        for (int i = commands.length - 1; i >= 0; i--) commands[i].undo();
    }
}
