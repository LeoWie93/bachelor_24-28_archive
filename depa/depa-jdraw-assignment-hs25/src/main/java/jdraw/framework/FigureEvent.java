/*
 * Copyright (c) 2025 Fachhochschule Nordwestschweiz (FHNW)
 * All Rights Reserved.
 */

package jdraw.framework;

/**
 * The FigureEvent class represents a change that has occurred to a figure within
 * the JDraw application. Such changes can include modifications to the figure's
 * position, size, or other attributes. This event is used to notify listeners
 * that a figure has been updated, allowing the application to respond
 * appropriately, such as by re-rendering the figure or updating the user
 * interface.
 * 
 * This record encapsulates the source figure that triggered the event, providing
 * a reference to the figure that has changed.
 * 
 * @see Figure
 * @see FigureListener
 * 
 * @author Dominik Gruntz &amp; Christoph Denzler
 * @version 2.5
 */
public record FigureEvent(
    /**
     * The figure that triggered the event. This figure has undergone a change,
     * prompting the creation of the event for listener notification.
     */
    Figure source
) { }
