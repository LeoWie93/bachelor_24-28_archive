package patterns.composite;

public abstract class Figure {
    private GroupFigure parent;

    public GroupFigure getParent() {
        return this.parent;
    }

    public void setParent(GroupFigure figure) {
        this.parent = figure;
    }

    protected void addParent(GroupFigure groupFigure) {
        if (this.parent != null) {
            throw new IllegalArgumentException("figure already has a parent");
        }
        this.parent = groupFigure;
    }

    public abstract void draw(String prefix);
}
