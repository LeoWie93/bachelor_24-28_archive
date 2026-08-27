package jdraw.figures.decorators;

import jdraw.framework.Figure;

import java.awt.*;

public class ImmovableFigureDecorator extends AbstractDecorator {

    public ImmovableFigureDecorator(Figure inner) {
        super(inner);
    }

    @Override
    public void move(int dx, int dy) {
        //do nothing
    }
}
