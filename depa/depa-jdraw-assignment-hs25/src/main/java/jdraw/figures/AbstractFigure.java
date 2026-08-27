package jdraw.figures;

import jdraw.framework.Figure;
import jdraw.framework.FigureEvent;
import jdraw.framework.FigureHandle;
import jdraw.framework.FigureListener;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class AbstractFigure implements Figure {
    private final List<FigureListener> figureListeners = new CopyOnWriteArrayList<>();
    private final FigureEvent figureEvent = new FigureEvent(this);

    public abstract List<FigureHandle> getHandles();

    public abstract void verticalFlip();

    public abstract void horizontalFlip();

    // The idea is to notify all listeners that are registered at this specific moment. Ignoring concurrent changes to the list
    public void notifyFigureListener() {
        for (FigureListener listener : this.figureListeners) {
            listener.figureChanged(this.figureEvent);
        }
    }

    /**
     * Adds a listener to this figure to observe changes such as movement or
     * resizing. Currently not implemented.
     *
     * @param listener the FigureListener to add
     */
    @Override
    public void addFigureListener(FigureListener listener) {
        if (listener == null || this.figureListeners.contains(listener)) {
            return;
        }

        this.figureListeners.add(listener);
    }

    /**
     * Removes a listener from this figure. Currently not implemented.
     *
     * @param listener the FigureListener to remove
     */
    @Override
    public void removeFigureListener(FigureListener listener) {
        this.figureListeners.remove(listener);
    }

    /**
     * Creates and returns a copy of this rectangle figure. Currently returns null
     * and is intended to be implemented in a future assignment.
     *
     * @return a clone of this figure, or null if not yet implemented
     */
    @Override
    public Figure clone() {
        return null;
    }
}
