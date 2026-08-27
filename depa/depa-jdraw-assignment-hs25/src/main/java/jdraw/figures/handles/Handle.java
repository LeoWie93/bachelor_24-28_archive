package jdraw.figures.handles;

import jdraw.framework.DrawView;
import jdraw.framework.Figure;
import jdraw.framework.FigureHandle;

import java.awt.*;
import java.awt.event.MouseEvent;

public class Handle implements FigureHandle {
    private static final int HANDLE_SIZE = 6;
    private HandleState state;

    public Handle(HandleState state) {
        this.state = state;
    }

    @Override
    public boolean contains(int x, int y) {
        Point loc = getLocation();
        return Math.abs(x - loc.x) < HANDLE_SIZE / 2 && Math.abs(y - loc.y) < HANDLE_SIZE / 2;
    }

    @Override
    public final void draw(Graphics g) {
        Point loc = getLocation();
        g.setColor(Color.WHITE);
        g.fillRect(loc.x - HANDLE_SIZE / 2, loc.y - HANDLE_SIZE / 2, HANDLE_SIZE, HANDLE_SIZE);
        g.setColor(Color.BLACK);
        g.drawRect(loc.x - HANDLE_SIZE / 2, loc.y - HANDLE_SIZE / 2, HANDLE_SIZE, HANDLE_SIZE);
    }

    public HandleState getState() {
        return state;
    }

    public void setState(HandleState state) {
        this.state = state;
    }

    @Override
    public Figure getOwner() {
        return this.state.getOwner();
    }

    @Override
    public Point getLocation() {
        return this.state.getLocation();
    }

    @Override
    public Cursor getCursor() {
        return this.state.getCursor();
    }

    @Override
    public void startInteraction(int x, int y, MouseEvent e, DrawView v) {
        this.state.startInteraction(x, y, e, v);
    }

    @Override
    public void dragInteraction(int x, int y, MouseEvent e, DrawView v) {
        this.state.dragInteraction(x, y, e, v);
    }

    @Override
    public void stopInteraction(int x, int y, MouseEvent e, DrawView v) {
        this.state.stopInteraction(x, y, e, v);
    }
}
