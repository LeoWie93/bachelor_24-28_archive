package jdraw.figures.handles;

import jdraw.figures.AbstractFigure;
import jdraw.framework.DrawView;
import jdraw.framework.Figure;

import java.awt.*;
import java.awt.event.MouseEvent;

public class SWState extends AbstractHandleState {

    public SWState(Figure owner) {
        super(owner);
    }

    @Override
    public Point getLocation() {
        Rectangle bounds = getOwner().getBounds();
        return new Point(bounds.x, bounds.y + bounds.height);
    }

    @Override
    public Cursor getCursor() {
        return Cursor.getPredefinedCursor(Cursor.SW_RESIZE_CURSOR);
    }

    @Override
    public void dragInteraction(int x, int y, MouseEvent e, DrawView v) {
        Rectangle bounds = getOwner().getBounds();

        if (y < bounds.y) {
            ((AbstractFigure) getOwner()).horizontalFlip();
        } else if (x > bounds.x + bounds.width) {
            ((AbstractFigure) getOwner()).verticalFlip();
        }

        getOwner().setBounds(
                new Point(x, y),
                new Point(bounds.x + bounds.width, bounds.y)
        );
    }
}
