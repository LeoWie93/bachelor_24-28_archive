package jdraw.grids;

import jdraw.framework.DrawGrid;

import java.awt.*;

public class Gridx50 implements DrawGrid {
    @Override
    public Point constrainPoint(Point p) {
        int x = ((p.x + 25) / 50) * 50;
        int y = ((p.y + 25) / 50) * 50;
        return new Point(x, y);
    }

    @Override
    public int getStepX(boolean right) {
        return 50;
    }

    @Override
    public int getStepY(boolean down) {
        return 50;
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
