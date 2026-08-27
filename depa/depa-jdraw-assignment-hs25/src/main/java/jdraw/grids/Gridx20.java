package jdraw.grids;

import jdraw.framework.DrawGrid;

import java.awt.*;

public class Gridx20 implements DrawGrid {
    @Override
    public Point constrainPoint(Point p) {
        int x = ((p.x + 10) / 20) * 20;
        int y = ((p.y + 10) / 20) * 20;
        return new Point(x, y);
    }

    @Override
    public int getStepX(boolean right) {
        return 20;
    }

    @Override
    public int getStepY(boolean down) {
        return 20;
    }

    @Override
    public void activate() {
    }

    @Override
    public void deactivate() {
    }

    @Override
    public void mouseDown() {
    }

    @Override
    public void mouseUp() {
    }
}
