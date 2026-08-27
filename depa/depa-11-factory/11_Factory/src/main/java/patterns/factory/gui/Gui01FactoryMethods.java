package patterns.factory.gui;

import patterns.factory.gui.Components.Button;
import patterns.factory.gui.Components.Field;
import patterns.factory.gui.Components.Frame;
import patterns.factory.gui.Components.Label;

public class Gui01FactoryMethods {

    public static void main(String[] args) {
        String version = args.length > 0 ? args[0] : "Swing";
        Frame f = newCalculatorFrame(version);
        f.setVisible(true);
    }

    private static Frame newCalculatorFrame(String version) {
        Frame f = newFrame(version, "Calculator");
        final Field x = newField(version, 10, true);
        final Field y = newField(version, 10, true);
        final Field sum = newField(version, 10, false);
        Button b = newButton(version, "Compute",
                source -> {
                    int ix = Integer.parseInt(x.getText());
                    int iy = Integer.parseInt(y.getText());
                    sum.setText("" + (ix + iy));
                }
        );
        f.setGrid(4, 2);
        f.add(newLabel(version, "x"));
        f.add(x);
        f.add(newLabel(version, "y"));
        f.add(y);
        f.add(newLabel(version, "Summe"));
        f.add(sum);
        f.add(b);
        return f;
    }

    static private Frame newFrame(String version, String title) {
        return switch (version) {
        case "AWT" -> new ComponentsAWT.FrameAWT(title);
        case "Swing" -> new ComponentsSwing.FrameSwing(title);
        //case "SWT" -> new ComponentsSWT.FrameSWT(title);
        case "FX" -> new ComponentsFX.FrameFX(title);
        default -> throw new IllegalStateException();
        };
    }

    static private Field newField(String version, int width, boolean enabled) {
        return switch (version) {
        case "AWT" -> new ComponentsAWT.FieldAWT(width, enabled);
        case "Swing" -> new ComponentsSwing.FieldSwing(width, enabled);
        //case "SWT" -> new ComponentsSWT.FieldSWT(enabled);
        case "FX" -> new ComponentsFX.FieldFX(width, enabled);
        default -> throw new IllegalStateException();
        };
    }

    static private Button newButton(String version, String label, Components.ActionListener listener) {
        return switch (version) {
        case "AWT" -> new ComponentsAWT.ButtonAWT(label, listener);
        case "Swing" -> new ComponentsSwing.ButtonSwing(label, listener);
        //case "SWT" -> new ComponentsSWT.ButtonSWT(label, listener);
        case "FX" -> new ComponentsFX.ButtonFX(label, listener);
        default -> throw new IllegalStateException();
        };
    }

    static private Label newLabel(String version, String text) {
        return switch (version) {
        case "AWT" -> new ComponentsAWT.LabelAWT(text);
        case "Swing" -> new ComponentsSwing.LabelSwing(text);
        //case "SWT" -> new ComponentsSWT.LabelSWT(text);
        case "FX" -> new ComponentsFX.LabelFX(text);
        default -> throw new IllegalStateException();
        };
    }
}
