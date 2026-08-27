package jdraw.figures.handles;

import jdraw.framework.DrawView;
import jdraw.framework.Figure;

import java.awt.*;
import java.awt.event.MouseEvent;

public class NEGroupState extends AbstractHandleState {

    public NEGroupState(Figure owner) {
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
        Rectangle ownerBounds = this.getOwner().getBounds();
        getOwner().setBounds(
                new Point((int) (x - ownerBounds.getWidth()), y),
                new Point(x, (int) (y + ownerBounds.getHeight()))
        );
    }
}
