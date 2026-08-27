package jdraw.figures;

import jdraw.figures.handles.*;
import jdraw.framework.FigureHandle;

import java.awt.*;
import java.util.List;

abstract class AbstractRectangularFigure extends AbstractFigure {

    private final Rectangle rectangle;

    private final Handle n = new Handle(new NState(this));
    private final Handle e = new Handle(new EState(this));
    private final Handle s = new Handle(new SState(this));
    private final Handle w = new Handle(new WState(this));
    private final Handle nw = new Handle(new NWState(this));
    private final Handle sw = new Handle(new SWState(this));
    private final Handle ne = new Handle(new NEState(this));
    private final Handle se = new Handle(new SEState(this));

    private final List<FigureHandle> handles = List.of(n, e, s, w, nw, sw, ne, se);

    AbstractRectangularFigure(int x, int y) {
        this.rectangle = new Rectangle(x, y, 0, 0);
    }

    @Override
    public List<FigureHandle> getHandles() {
        return this.handles;
    }

    @Override
    public void horizontalFlip() {
        HandleState nwState = nw.getState();
        nw.setState(sw.getState());
        sw.setState(nwState);

        HandleState neState = ne.getState();
        ne.setState((se.getState()));
        se.setState(neState);

        HandleState nState = n.getState();
        n.setState(s.getState());
        s.setState(nState);
    }

    @Override
    public void verticalFlip() {
        HandleState nwState = nw.getState();
        nw.setState(ne.getState());
        ne.setState(nwState);

        HandleState swState = sw.getState();
        sw.setState(se.getState());
        se.setState(swState);

        HandleState wState = w.getState();
        w.setState(e.getState());
        e.setState(wState);
    }

    @Override
    public void setBounds(Point origin, Point corner) {
        Rectangle original = new Rectangle(this.rectangle);
        rectangle.setFrameFromDiagonal(origin, corner);
        if (!original.equals(rectangle)) {
            this.notifyFigureListener();
        }
    }

    @Override
    public void move(int dx, int dy) {
        if (dx != 0 || dy != 0) {
            rectangle.translate(dx, dy);
            this.notifyFigureListener();
        }
    }

    @Override
    public Rectangle getBounds() {
        return this.rectangle.getBounds();
    }

    /**
     * Checks whether the specified point is inside the bounds of the rectangle.
     *
     * @param x the x-coordinate of the point to check
     * @param y the y-coordinate of the point to check
     * @return true if the point is within the rectangle; false otherwise
     */
    @Override
    public boolean contains(int x, int y) {
        return rectangle.contains(x, y);
    }
}
