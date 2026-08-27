/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package jdraw.figures;

import java.awt.*;

/**
 * The Rect class represents a oval figure in JDraw. This class utilizes
 * the java.awt.Ellipse2D.Double class to handle the geometric properties and drawing
 * of the oval, thereby reusing existing functionality for managing
 * rectangular shapes.
 * <p>
 * This implementation of the Figure interface provides basic functionality for
 * rendering, moving, and manipulating oval figures within the drawing
 * application. It includes methods for drawing the oval, adjusting its
 * bounds, and determining if a point lies within the oval.
 * <p>
 * Note: The current implementation does not yet notify listeners of changes,
 * nor does it provide actual handles or cloning functionality. These areas are
 * marked for future development.
 *
 * @author Christoph Denzler &amp; Dominik Gruntz
 */
public class Oval extends AbstractRectangularFigure {
    private static final long serialVersionUID = 9120181044386552132L;

    /**
     * Constructs a new oval with the specified position and dimensions.
     *
     * @param x the x-coordinate of the upper-left corner of the oval
     * @param y the y-coordinate of the upper-left corner of the oval
     */
    public Oval(int x, int y) {
        super(x, y);
    }

    /**
     * @param g the graphics context to use for drawing
     */
    @Override
    public void draw(Graphics g) {
        Rectangle bounds = this.getBounds();
        g.setColor(Color.WHITE);
        g.fillOval(bounds.x, bounds.y, bounds.width, bounds.height);
        g.setColor(Color.BLACK);
        g.drawOval(bounds.x, bounds.y, bounds.width, bounds.height);
    }
}
