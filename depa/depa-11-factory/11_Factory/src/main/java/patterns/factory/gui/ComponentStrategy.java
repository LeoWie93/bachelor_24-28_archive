package patterns.factory.gui;

public interface ComponentStrategy {
    Components.Frame newFrame(String title);

    Components.Button newButton(String label, Components.ActionListener listener);

    Components.Field newField(int width, boolean enabled);

    Components.Label newLabel(String text);
}
