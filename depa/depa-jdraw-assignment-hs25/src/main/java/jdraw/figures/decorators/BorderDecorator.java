package jdraw.figures.decorators;

import jdraw.framework.Figure;

import java.awt.*;

public class BorderDecorator extends AbstractDecorator {
    public BorderDecorator(Figure inner) {
        super(inner);
    }

    @Override
    public void draw(Graphics g) {
        super.draw(g);
        Rectangle bounds = this.getBounds();
        g.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    @Override
    public Rectangle getBounds() {
        Rectangle bounds = super.getBounds();
        bounds.grow(5, 5);
        return bounds;
    }
}
