package jdraw.figures.handles;

import jdraw.framework.DrawView;
import jdraw.framework.Figure;

import java.awt.event.MouseEvent;

abstract class AbstractHandleState implements HandleState {
    private Figure owner;

    AbstractHandleState(Figure owner) {
        this.owner = owner;
    }

    @Override
    public void startInteraction(int x, int y, MouseEvent e, DrawView v) {
        //TODO currently not needed
    }

    @Override
    public void stopInteraction(int x, int y, MouseEvent e, DrawView v) {
    }

    @Override
    public void setOwner(Figure owner) {
        this.owner = owner;
    }

    @Override
    public Figure getOwner() {
        return owner;
    }
}
