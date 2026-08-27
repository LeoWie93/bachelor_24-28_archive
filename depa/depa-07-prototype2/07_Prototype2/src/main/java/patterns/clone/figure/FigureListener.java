/*
 * Copyright (c) 2024 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package patterns.clone.figure;

/**
 * Listener interested in figure changes.
 */
public interface FigureListener {

    /**
     * Sent when a figure has changed.
     *
     * @param e figure event
     */
    void figureChanged(FigureEvent e);
}
