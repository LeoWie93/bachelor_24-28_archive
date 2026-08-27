/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package jdraw.framework;

/**
 * The DrawModelEvent class represents an event that indicates changes in a draw
 * model. This event is triggered whenever figures are added, removed, or
 * modified within the model, such as changes to their size, position, or other
 * attributes. Additionally, it handles events where multiple figures are
 * affected, like when the entire drawing is cleared or the order of figures is
 * changed.
 * 
 * This event provides crucial information for listeners to react accordingly,
 * ensuring that the user interface remains synchronized with the state of the
 * draw model.
 * 
 * @see DrawModelListener
 * @see FigureListener
 * @see DrawModel
 * @see Figure
 * 
 * @author Dominik Gruntz &amp; Christoph Denzler
 * @version 2.5
 */
public record DrawModelEvent(
    /**
     * The draw model that triggered the event. This represents the source of the
     * change and allows listeners to identify which model the event pertains to.
     */
    DrawModel source,

    /**
     * The figure associated with the event, if applicable. For events like
     * <code>DRAWING_CLEARED</code> or <code>DRAWING_CHANGED</code>, this field will
     * be <code>null</code> since no single figure is directly involved.
     */
    Figure figure,

    /**
     * The actual type of the event that is being reported. See the enum declared in
     * this class for details.
     */
    Type type
) {

    /**
     * The Type enum defines the different types of events that can occur within a
     * draw model and that can be detected and handled by listeners.
     */
    public enum Type {
        /**
         * Indicates that a figure was added to the draw model.
         */
        FIGURE_ADDED,

        /**
         * Indicates that a figure was removed from the draw model.
         */
        FIGURE_REMOVED,

        /**
         * Indicates that a figure's position, size, or other attributes were changed in
         * the draw model.
         */
        FIGURE_CHANGED,

        /**
         * Indicates that the entire drawing was cleared, meaning all figures were
         * removed from the draw model at once.
         */
        DRAWING_CLEARED,

        /**
         * Indicates that multiple changes occurred, such as when the order of figures
         * is altered. This event suggests that the entire scene needs to be redrawn,
         * but that no figures were added or removed.
         */
        DRAWING_CHANGED
    }

}
