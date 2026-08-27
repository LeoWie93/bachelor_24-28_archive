package patterns.composite.sol2;

public abstract class Figure {
    public abstract void draw(String prefix);
    boolean contained; // indicates whether this figure is part of a composite
}
