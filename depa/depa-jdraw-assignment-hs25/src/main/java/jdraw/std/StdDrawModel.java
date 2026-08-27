/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package jdraw.std;

import jdraw.framework.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * @author Leonardo Wiedemeier
 */
public class StdDrawModel implements DrawModel {

    private List<Figure> figures = new ArrayList<>();
    private final List<DrawModelListener> changeListener = new ArrayList<>();

    private final FigureListener figureListener = (e) -> {
        this.notifyDrawModelListener(e.source(), DrawModelEvent.Type.FIGURE_CHANGED);
    };

    @Override
    public void addFigure(Figure f) {
        if (this.figures.contains(f)) {
            return;
        }

        f.addFigureListener(this.figureListener);

        this.figures.add(f);

        this.notifyDrawModelListener(f, DrawModelEvent.Type.FIGURE_ADDED);
    }

    @Override
    public Stream<Figure> getFigures() {
        return this.figures.stream();
    }

    @Override
    public void removeFigure(Figure f) {
        if (!this.figures.contains(f)) {
            return;
        }

        f.removeFigureListener(this.figureListener);
        this.figures.remove(f);

        this.notifyDrawModelListener(f, DrawModelEvent.Type.FIGURE_REMOVED);
    }

    @Override
    public void addModelChangeListener(DrawModelListener listener) {
        this.changeListener.add(listener);
    }

    @Override
    public void removeModelChangeListener(DrawModelListener listener) {
        this.changeListener.remove(listener);
    }

    /**
     * The draw command handler. Initialized here with a dummy implementation.
     */
    // TODO: Initialize with the appropriate implementation for undo/redo
    // functionality.
    private DrawCommandHandler handler = new MyDrawCommandHandler();

    /**
     * Retrieve the draw command handler in use.
     *
     * @return the draw command handler.
     */
    @Override
    public DrawCommandHandler getDrawCommandHandler() {
        return handler;
    }

    @Override
    public void setFigureIndex(Figure f, int index) {
        if (!this.figures.contains(f)) {
            throw new IllegalArgumentException();
        }

        if (index < 0 || this.figures.size() <= index) {
            throw new IndexOutOfBoundsException();
        }

        this.figures.remove(f);
        this.figures.add(index, f);

        this.notifyDrawModelListener(null, DrawModelEvent.Type.DRAWING_CHANGED);
    }

    @Override
    public void removeAllFigures() {
        for (Figure figure : this.figures) {
            figure.removeFigureListener(this.figureListener);
        }

        this.figures.clear();
        this.notifyDrawModelListener(null, DrawModelEvent.Type.DRAWING_CLEARED);
    }

    private void notifyDrawModelListener(Figure figure, DrawModelEvent.Type type) {
        DrawModelEvent event = new DrawModelEvent(this, figure, type);

        List<DrawModelListener> currentDrawModelListeners = new ArrayList<>(this.changeListener);
        for (DrawModelListener listener : currentDrawModelListeners) {
            listener.modelChanged(event);
        }
    }
}
