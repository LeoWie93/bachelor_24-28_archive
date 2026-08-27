package patterns.composite.sol3a;

import patterns.composite.sol3a.Figure.AbstractGroupFigure;

public class GroupFigure extends AbstractGroupFigure {
    private final String name;

    public GroupFigure(GroupFigure parent, String name) {
        super(parent);
        this.name = name;
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
        for (Figure f : getFigures()) {
            f.draw(prefix + ">>");
        }
    }
}
