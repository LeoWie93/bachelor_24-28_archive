package jdraw.figures.decorators;

import jdraw.framework.Figure;

import java.awt.*;

public class ColorRedDecorator extends AbstractDecorator {

    public ColorRedDecorator(Figure inner) {
        super(inner);
    }

    @Override
    public void draw(Graphics g) {
        super.draw(new ColorRedGraphicsDecorator(g));
    }
}
