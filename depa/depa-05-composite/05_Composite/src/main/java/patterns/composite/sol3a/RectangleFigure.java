package patterns.composite.sol3a;

public class RectangleFigure extends Figure {
    private final String name;

    public RectangleFigure(GroupFigure parent, String name) {
        super(parent);
        this.name = name;
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
    }
}
