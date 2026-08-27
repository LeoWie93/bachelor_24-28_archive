package patterns.factory.gui;

import patterns.factory.gui.Components.Button;
import patterns.factory.gui.Components.Field;
import patterns.factory.gui.Components.Frame;
import patterns.factory.gui.Components.Label;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Gui03FactoryStrategy {

    public static void main(String[] args) {
        // implement SWING and FX aswell
        ComponentStrategy c = new AWTComponentStrategy();
        Frame f = newCalculatorFrame(c);
        f.setVisible(true);
    }

    private static Frame newCalculatorFrame(ComponentStrategy c) {
        Frame f = c.newFrame("Calculator");
        final Field x = c.newField(10, true);
        final Field y = c.newField(10, true);
        final Field sum = c.newField(10, false);
        Button b = c.newButton("Compute",
                source -> {
                    int ix = Integer.parseInt(x.getText());
                    int iy = Integer.parseInt(y.getText());
                    sum.setText("" + (ix + iy));
                }
        );
        f.setGrid(4, 2);
        f.add(c.newLabel("x"));
        f.add(x);
        f.add(c.newLabel("y"));
        f.add(y);
        f.add(c.newLabel("Summe"));
        f.add(sum);
        f.add(b);
        return f;
    }
}
