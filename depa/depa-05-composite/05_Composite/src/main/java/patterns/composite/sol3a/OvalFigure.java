package patterns.composite.sol3a;

public class OvalFigure extends Figure {
    private final String name;

    public OvalFigure(GroupFigure parent, String name) {
        super(parent);
        this.name = name;
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
    }
}
