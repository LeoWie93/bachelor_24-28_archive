package patterns.clone.figure;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Rectangle;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RectangleTest {
    public static final int X = 1;
    public static final int Y = 2;
    public static final int W = 3;
    public static final int H = 4;

    private Rectangle r;
    private RectangleFigure f;

    @BeforeEach
    public void setUp() {
        r = new Rectangle(X, Y, W, H);
        f = new RectangleFigure(r);
    }

    @Test
    public void test1() {
        checkInformationHiding(f);
    }

    @Test
    public void test2() {
        f.getBounds().width = 100;
        checkInformationHiding(f);
    }

    @Test
    public void test3() {
        r.height = r.width;
        checkInformationHiding(f);
    }

    public void checkInformationHiding(RectangleFigure f) {
        Rectangle bounds = f.getBounds();
        assertEquals(X, bounds.x);
        assertEquals(Y, bounds.y);
        assertEquals(W, bounds.width);
        assertEquals(H, bounds.height);
    }
}
