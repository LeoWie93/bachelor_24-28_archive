package patterns.composite;

import java.util.LinkedList;
import java.util.List;

public class GroupFigure extends Figure {
    private final String name;
    private final List<Figure> figures = new LinkedList<>();

    public GroupFigure(String name, Figure... figures) {
        this.name = name;
        for (Figure f : figures) {
            f.addParent(this);
            addFigure(f);
        }
    }

    public List<Figure> getChildren() {
        return this.figures;
    }

    public void addFigure(Figure f) {
        // if(f.contained || this.contained || f == this) throw new IllegalArgumentException(); -- enforce bottom up construction
        if (f.getParent() != null) {
            throw new IllegalArgumentException();
        }

        if (f instanceof GroupFigure) {
            GroupFigure g = this;
            while (g.getParent() != null) g = g.getParent();
            if (g == f) {
                throw new IllegalArgumentException();
            }
        }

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
