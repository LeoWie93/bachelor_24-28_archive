package logo;

import logo.commands.Command;
import logo.commands.control.NotFoundCommand;
import logo.commands.turtle.CompositeCommand;
import logo.commands.turtle.TurtleCommand;

import java.awt.dnd.DragGestureListener;
import java.util.*;

public class StdMacroManager implements MacroManager {
    private final LogoInterpreter interpreter;
    private final Map<String, CompositeCommand> macros = new HashMap<>();
    private boolean recording = false;
    private String currentMacroName;
    private List<TurtleCommand> currentMacroList = new ArrayList<>();

    public StdMacroManager(LogoInterpreter interpreter) {
        this.interpreter = interpreter;
    }

    /**
     * Indicates whether a macro is currently being recorded.
     */
    @Override
    public boolean isRecordingMacro() {
        return this.recording;
    }

    /**
     * Adds a command to the current macro. If this method is invoked while no
     * macro is being recorded, then a NullPointerException should be thrown.
     */
    @Override
    public void addCommand(TurtleCommand command) {
        this.currentMacroList.add(command);
    }

    /**
     * Starts the recording of a new macro.
     */
    @Override
    public void startMacro(String name) {
        this.recording = true;
        this.currentMacroName = name;
    }

    /**
     * Closes the recording of the current macro and registers the macro under its
     * name.
     */
    @Override
    public void endMacro() {
        CompositeCommand cc = new CompositeCommand(currentMacroName);
        for (TurtleCommand turtleCommand : this.currentMacroList) {
            cc.add(turtleCommand);
        }
        this.macros.put(currentMacroName, cc);

        this.currentMacroName = null;
        this.currentMacroList.clear();
    }

    /**
     * Returns the macro command with a given name. If no macro can be found with
     * this name, then a NotFoundCommand is returned.
     */
    @Override
    public Command getCommand(String name) {
        return this.macros.get(name) ? this.macros.get(name) : new NotFoundCommand(name);
    }
}
