package jdraw.figures;

import jdraw.figures.handles.Handle;
import jdraw.figures.handles.NEGroupState;
import jdraw.framework.Figure;
import jdraw.framework.FigureGroup;
import jdraw.framework.FigureHandle;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class GroupFigure extends AbstractFigure implements FigureGroup {

    //TODO implement the rest of the handles
    private final Handle ne = new Handle(new NEGroupState(this));
    //    private final Handle se = new Handle(new NEGroupState(this));
    //    private final Handle sw = new Handle(new NEGroupState(this));
    //    private final Handle nw = new Handle(new NEGroupState(this));

    List<Figure> figures;
    List<FigureHandle> handles = List.of(ne);

    public GroupFigure(List<Figure> figures) {
        this.figures = new ArrayList<>(figures);
    }

    @Override
    public Stream<Figure> getFigureParts() {
        return this.figures.stream();
    }

    @Override
    public void draw(Graphics g) {
        this.figures.forEach(f -> f.draw(g));
    }

    @Override
    public void move(int dx, int dy) {
        this.figures.forEach(f -> f.move(dx, dy));
        this.notifyFigureListener();
    }

    @Override
    public boolean contains(int x, int y) {
        return this.getBounds().contains(x, y);
    }

    //FYI: this only moves the whole group in relation to the new origin provided.
    // TODO implement resize of entire composite (calc new ratios etc for all inner figues?
    @Override
    public void setBounds(Point origin, Point corner) {
        Rectangle currentBounds = this.getBounds();
        this.move((int) (origin.getX() - currentBounds.getX()), (int) (origin.getY() - currentBounds.getY()));
    }

    @Override
    public Rectangle getBounds() {
        Rectangle bounds = this.figures.getFirst().getBounds();
        this.figures.stream().skip(1).forEach(f -> bounds.add(f.getBounds()));

        return bounds;
    }

    @Override
    public List<FigureHandle> getHandles() {
        return this.handles;
    }

    @Override
    public void verticalFlip() {

    }

    @Override
    public void horizontalFlip() {

    }

    @Override
    public Figure clone() {
        return null;
    }
}