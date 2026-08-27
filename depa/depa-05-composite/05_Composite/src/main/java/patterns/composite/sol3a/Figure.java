package patterns.composite.sol3a;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public abstract class Figure {
    public Figure(AbstractGroupFigure parent) {
        if (parent != null) parent.addFigure(this);
    }

    public abstract void draw(String prefix);

    public static abstract class AbstractGroupFigure extends Figure {
        private final List<Figure> figures = new LinkedList<>();

        public AbstractGroupFigure(AbstractGroupFigure parent) {
            super(parent);
        }

        private void addFigure(Figure f) {
            figures.add(f);
        }

        public final List<Figure> getFigures() {
            return Collections.unmodifiableList(figures);
        }

    }
}
