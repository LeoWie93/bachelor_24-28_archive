package jdraw.std;

import jdraw.framework.DrawCommand;
import jdraw.framework.DrawCommandHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MyDrawCommandHandler implements DrawCommandHandler {
    private final Stack<DrawCommand> done = new Stack<>();
    private final Stack<DrawCommand> undone = new Stack<>();

    private boolean recordingScript = false;
    private final List<DrawCommand> currentMacroList = new ArrayList<>();

    @Override
    public void addCommand(DrawCommand cmd) {
        this.undone.clear();
        if (this.recordingScript) {
            this.currentMacroList.add(cmd);
        } else {
            this.done.add(cmd);
        }
    }

    @Override
    public void undo() {
        DrawCommand command = this.done.pop();
        command.undo();
        this.undone.add(command);
    }

    @Override
    public void redo() {
        DrawCommand command = this.undone.pop();
        command.redo();
        this.done.add(command);
    }

    @Override
    public boolean undoPossible() {
        return !this.done.empty();
    }

    @Override
    public boolean redoPossible() {
        return !this.undone.empty();
    }

    @Override
    public void beginScript() {
        if (this.recordingScript) {
            throw new IllegalStateException();
        }
        System.out.println("begin script code");

        this.recordingScript = true;
    }

    @Override
    public void endScript() {
        //do we want to throw or handle it empty?

        System.out.println("end script code");
        if (!this.currentMacroList.isEmpty()) {
            this.done.add(new MacroCommand(this.currentMacroList));
            this.currentMacroList.clear();
        }

        this.recordingScript = false;
    }

    @Override
    public void clearHistory() {
        this.done.clear();
        this.undone.clear();
    }
}
