package jdraw.figures.handles;

import jdraw.figures.AbstractFigure;
import jdraw.framework.DrawView;
import jdraw.framework.Figure;

import java.awt.*;
import java.awt.event.MouseEvent;

public class NState extends AbstractHandleState {

    public NState(Figure owner) {
        super(owner);
    }

    @Override
    public Point getLocation() {
        Rectangle bounds = getOwner().getBounds();
        return new Point(bounds.x + bounds.width / 2, bounds.y);
    }

    @Override
    public Cursor getCursor() {
        return Cursor.getPredefinedCursor(Cursor.N_RESIZE_CURSOR);
    }

    @Override
    public void dragInteraction(int x, int y, MouseEvent e, DrawView v) {
        Rectangle bounds = getOwner().getBounds();

        if (y > bounds.y + bounds.height) {
            ((AbstractFigure) getOwner()).horizontalFlip();
        }

        getOwner().setBounds(
                new Point(bounds.x, y),
                new Point(bounds.x + bounds.width, bounds.y + bounds.height)
        );
    }
}
