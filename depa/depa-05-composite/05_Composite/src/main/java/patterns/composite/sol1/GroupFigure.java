package patterns.composite.sol1;

import java.util.LinkedList;
import java.util.List;

public class GroupFigure extends Figure {
    private final String name;
    private final List<Figure> figures = new LinkedList<>();

    public GroupFigure(String name, Figure... figures) {
        this.name = name;
        for (Figure f : figures) {
            addFigure(f);
        }
    }

    public void addFigure(Figure f) {
        if (f instanceof GroupFigure) {
            GroupFigure gf = this;
            while (gf != null && gf != f) {
                gf = gf.parent;
            }
            if (gf == f) {
                throw new IllegalArgumentException();
            }
        }

        if (f.parent != null) {
            throw new IllegalArgumentException();
        }

        figures.add(f);
        f.parent = this;
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
        for (Figure f : figures) {
            f.draw(prefix + ">>");
        }
    }
}
