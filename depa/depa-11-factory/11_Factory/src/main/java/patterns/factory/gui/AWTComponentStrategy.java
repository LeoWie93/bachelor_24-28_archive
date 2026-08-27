package patterns.factory.gui;

public class AWTComponentStrategy implements ComponentStrategy {
    @Override
    public Components.Frame newFrame(String title) {
        return new ComponentsAWT.FrameAWT(title);
    }

    @Override
    public Components.Button newButton(String label, Components.ActionListener listener) {
        return new ComponentsAWT.ButtonAWT(label, listener);
    }

    @Override
    public Components.Field newField(int width, boolean enabled) {
        return new ComponentsAWT.FieldAWT(width, enabled);
    }

    @Override
    public Components.Label newLabel(String text) {
        return new ComponentsAWT.LabelAWT(text);
    }
}
