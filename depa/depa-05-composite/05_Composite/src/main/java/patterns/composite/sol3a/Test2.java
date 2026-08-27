package patterns.composite.sol3a;

public class Test2 {
    public static void main(String[] args) {
        GroupFigure g2 = new GroupFigure(null, "g2");
        GroupFigure g1 = new GroupFigure(g2, "g1");
        new RectangleFigure(g1, "f1");
        new RectangleFigure(g1, "f2");
        new OvalFigure(g2, "f3");
        // it is not possible to add g2 to g1
        // g1.addFigure(g2);

        g2.draw("");
    }
}
