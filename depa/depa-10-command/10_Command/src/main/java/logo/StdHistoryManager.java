package logo;

import logo.commands.turtle.TurtleCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class StdHistoryManager implements HistoryManager {
    private final LogoInterpreter interpreter;
    private final List<TurtleCommand> undoCommandStack = new ArrayList<>();
    private final List<TurtleCommand> redoCommandStack = new ArrayList<>();

    public StdHistoryManager(LogoInterpreter interpreter) {
        this.interpreter = interpreter;
    }

    /**
     * Adds a command to the history. The invoker of the add method is responsible
     * to execute the command, method add only registers the command in the
     * history for a subsequent undo/redo call.
     */
    @Override
    public void addCommand(TurtleCommand command) {
        this.undoCommandStack.add(command);
        this.redo();
    }

    /**
     * Clears the history.
     */
    @Override
    public void clear() {
        this.undoCommandStack.clear();
        this.redoCommandStack.clear();
    }

    /**
     * Performs an undo operation with the effect, that method getCommand returns
     * a list which does not contain the latest operation. If an undo is not
     * possible as the list of commands is empty, a message should be printed on
     * the console. Method undo is also responsible to actualize the window by
     * invoking interpreter.repaint().
     */
    @Override
    public void undo() {
        if (!this.undoCommandStack.isEmpty()) {
            this.redoCommandStack.add(this.undoCommandStack.removeLast());
            this.interpreter.repaint();
        } else {
            System.out.println("no history to undo");
        }
    }

    /**
     * Restores the least recently undone operation. If a redo is not possible as
     * no pending undone commands are available, a message should be printed on
     * the console. Method redo is also responsible to actualize the window by
     * executing the command to redo.
     */
    @Override
    public void redo() {
        if (!this.redoCommandStack.isEmpty()) {
            this.undoCommandStack.add(this.redoCommandStack.removeLast());
            this.interpreter.repaint();
        } else {
            System.out.println("no history to redo");
        }
    }

    /**
     * Returns all commands which have been registered. This method is used by
     * method LogoInterpreter.repaint().
     */
    @Override
    public Iterable<TurtleCommand> getCommands() {
        return this.undoCommandStack;
    }
}
