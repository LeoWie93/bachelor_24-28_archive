package jdraw.figures.decorators;

import jdraw.framework.DrawContext;
import jdraw.framework.Figure;

import java.awt.event.ActionListener;
import java.util.List;

public class BorderDecoratorFactory implements DecoratorFactory {
    private String name;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public ActionListener createActionListener(DrawContext context) {
        return (e) -> {
            List<Figure> selected = context.getView().getSelection();
            context.getView().clearSelection();

            for (Figure figure : selected) {
                context.getView().getModel().removeFigure(figure);
                BorderDecorator borderDec = new BorderDecorator(figure);
                context.getView().getModel().addFigure(borderDec);
            }
        };
    }
}
