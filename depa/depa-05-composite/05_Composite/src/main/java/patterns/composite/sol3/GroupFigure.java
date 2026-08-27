package patterns.composite.sol3;

import java.util.LinkedList;
import java.util.List;

public class GroupFigure extends Figure {
    private final String name;
    private final List<Figure> figures = new LinkedList<>();

    public GroupFigure(GroupFigure parent, String name) {
        super(parent);
        this.name = name;
    }

    void addFigure(Figure f) {
        figures.add(f);
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
        for (Figure f : figures) {
            f.draw(prefix + ">>");
        }
    }
}
