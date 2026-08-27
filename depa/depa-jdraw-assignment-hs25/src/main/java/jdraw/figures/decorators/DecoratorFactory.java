package jdraw.figures.decorators;

import jdraw.framework.DrawContext;

import java.awt.event.ActionListener;

public interface DecoratorFactory {
    public String getName();

    public void setName(String name);

    public ActionListener createActionListener(DrawContext context);
}
