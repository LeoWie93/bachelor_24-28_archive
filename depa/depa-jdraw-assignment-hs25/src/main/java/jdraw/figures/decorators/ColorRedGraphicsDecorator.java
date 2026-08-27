package jdraw.figures.decorators;

import java.awt.*;

public class ColorRedGraphicsDecorator extends AbstractGraphicsDecorator {
    ColorRedGraphicsDecorator(Graphics inner) {
        super(inner);
    }

    @Override
    public void setColor(Color c) {
        super.setColor(Color.RED);
    }
}
