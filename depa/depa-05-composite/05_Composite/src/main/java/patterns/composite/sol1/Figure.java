package patterns.composite.sol1;

public abstract class Figure {
    public abstract void draw(String prefix);
    GroupFigure parent;
}
