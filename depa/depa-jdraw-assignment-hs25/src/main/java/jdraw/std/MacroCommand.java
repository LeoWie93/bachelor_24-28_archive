package jdraw.std;

import jdraw.framework.DrawCommand;

import java.util.ArrayList;
import java.util.List;

public class MacroCommand implements DrawCommand {
    private final List<DrawCommand> commands = new ArrayList<>();

    MacroCommand(List<DrawCommand> commands) {
        this.commands.addAll(commands);
    }

    @Override
    public void redo() {
        int index = 0;
        while (index < this.commands.size()) {
            this.commands.get(index).redo();
            index++;
        }
    }

    @Override
    public void undo() {
        int index = this.commands.size() - 1;
        while (index >= 0) {
            this.commands.get(index).undo();
            index--;
        }
    }
}
