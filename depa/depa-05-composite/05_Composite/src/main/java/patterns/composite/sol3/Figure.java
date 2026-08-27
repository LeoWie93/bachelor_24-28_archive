package patterns.composite.sol3;

public abstract class Figure {
    public Figure(GroupFigure parent) {
        if (parent != null) parent.addFigure(this);
    }

    public abstract void draw(String prefix);
}
