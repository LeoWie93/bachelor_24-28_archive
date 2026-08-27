package jdraw.figures.handles;

import jdraw.figures.AbstractFigure;
import jdraw.framework.DrawView;
import jdraw.framework.Figure;

import java.awt.*;
import java.awt.event.MouseEvent;

public class NEState extends AbstractHandleState {

    public NEState(Figure owner) {
        super(owner);
    }

    @Override
    public Point getLocation() {
        Rectangle bounds = getOwner().getBounds();
        return new Point(bounds.x + bounds.width, bounds.y);
    }

    @Override
    public Cursor getCursor() {
        return Cursor.getPredefinedCursor(Cursor.NE_RESIZE_CURSOR);
    }

    @Override
    public void dragInteraction(int x, int y, MouseEvent e, DrawView v) {
        Rectangle bounds = getOwner().getBounds();

        if (y > bounds.y + bounds.height) {
            ((AbstractFigure) getOwner()).horizontalFlip();
        } else if (x < bounds.x) {
            ((AbstractFigure) getOwner()).verticalFlip();
        }

        getOwner().setBounds(
                new Point(bounds.x, y),
                new Point(bounds.x + (x - bounds.x), bounds.y + bounds.height)
        );
    }
}
