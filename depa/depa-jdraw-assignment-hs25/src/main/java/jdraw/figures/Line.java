/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package jdraw.figures;

import jdraw.figures.handles.*;
import jdraw.framework.Figure;
import jdraw.framework.FigureHandle;

import java.awt.*;
import java.awt.geom.Line2D;
import java.io.Serial;
import java.util.List;

/**
 * The Line class represents a line figure in JDraw. This class utilizes
 * the java.awt.Line2D.Double class to handle the geometric properties and drawing
 * of the line, thereby reusing existing functionality for managing
 * rectangular shapes.
 * <p>
 * This implementation of the Figure interface provides basic functionality for
 * rendering, moving, and manipulating line figures within the drawing
 * application. It includes methods for drawing the line, adjusting its
 * bounds, and determining if a point lies within the line.
 * <p>
 * Note: The current implementation does not yet notify listeners of changes,
 * nor does it provide actual handles or cloning functionality. These areas are
 * marked for future development.
 *
 * @author Christoph Denzler &amp; Dominik Gruntz
 */
public class Line extends AbstractFigure {
    @Serial
    private static final long serialVersionUID = 9120181044386552132L;

    private final Line2D.Double line;


    private final Handle nw = new Handle(new NWState(this));
    private final Handle sw = new Handle(new SWState(this));
    private final Handle ne = new Handle(new NEState(this));
    private final Handle se = new Handle(new SEState(this));
    private final List<FigureHandle> handles = List.of(nw, sw, ne, se);

    /**
     * Constructs a new line with the specified position and dimensions.
     *
     * @param x the x-coordinate of the upper-left corner of the line
     * @param y the y-coordinate of the upper-left corner of the line
     * @param w the width of the line
     * @param h the height of the line
     */
    public Line(int x, int y, int w, int h) {
        this.line = new Line2D.Double(x, y, w, h);
    }

    /**
     * @param g the graphics context to use for drawing
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawLine((int) this.line.getX1(), (int) this.line.getY1(), (int) this.line.getX2(), (int) this.line.getY2());
    }

    /**
     * @param origin the first corner point of the line
     * @param corner the opposite corner point of the line
     */
    @Override
    public void setBounds(Point origin, Point corner) {
        this.line.setLine(origin.getX(), origin.getY(), corner.getX(), corner.getY());
        this.notifyFigureListener();
    }

    /**
     * Moves the line by the specified distances along the x and y axes.
     *
     * @param dx the distance to move along the x-axis
     * @param dy the distance to move along the y-axis
     */
    @Override
    public void move(int dx, int dy) {
        if (dx == 0 && dy == 0) {
            return;
        }

        this.line.x1 = this.line.getX1() + dx;
        this.line.y1 = this.line.getY1() + dy;

        this.line.x2 = this.line.getX2() + dx;
        this.line.y2 = this.line.getY2() + dy;

        this.notifyFigureListener();
    }

    /**
     * Checks whether the specified point is inside the bounds of the line.
     *
     * @param x the x-coordinate of the point to check
     * @param y the y-coordinate of the point to check
     * @return true if the point is within the line; false otherwise
     */
    @Override
    public boolean contains(int x, int y) {
        return this.line.ptSegDistSq(x, y) < 16;
    }

    /**
     * Returns the bounding line of this figure.
     *
     * @return a line representing the bounds of this figure
     */
    @Override
    public Rectangle getBounds() {
        return this.line.getBounds();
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
    }

    @Override
    public void verticalFlip() {
        HandleState nwState = nw.getState();
        nw.setState(ne.getState());
        ne.setState(nwState);

        HandleState swState = sw.getState();
        sw.setState(se.getState());
        se.setState(swState);
    }

    @Override
    public Figure clone() {
        return null;
    }
}
