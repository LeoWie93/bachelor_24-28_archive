package patterns.composite.sol2;

import java.util.LinkedList;
import java.util.List;

public final class GroupFigure extends Figure {
    private final String name;
    private final List<Figure> figures = new LinkedList<>();

    public GroupFigure(String name, Figure... figures) {
        this.name = name;
        for (Figure f : figures) {
            addFigure(f);
        }
    }

    public void addFigure(Figure f) {
        if (f.contained || contained || f == this) throw new IllegalArgumentException();
        f.contained = true;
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
