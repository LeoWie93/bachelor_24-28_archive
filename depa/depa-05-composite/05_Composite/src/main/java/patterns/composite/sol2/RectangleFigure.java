package patterns.composite.sol2;

public class RectangleFigure extends Figure {
    private final String name;

    public RectangleFigure(String name) {
        this.name = name;
    }

    @Override
    public void draw(String prefix) {
        System.out.println(prefix + name);
    }
}
