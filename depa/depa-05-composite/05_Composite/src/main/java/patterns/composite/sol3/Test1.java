package patterns.composite.sol3;


public class Test1 {
    public static void main(String[] args) {
        GroupFigure g1 = new GroupFigure(null, "g1");
        GroupFigure g2 = new GroupFigure(null, "g2");
        new RectangleFigure(g1, "f1");
        new RectangleFigure(g1, "f2");
        new OvalFigure(g2, "f3");
        // it is not possible to add f1 to g2 as well!

        g1.draw("");
        g2.draw("");
    }
}
