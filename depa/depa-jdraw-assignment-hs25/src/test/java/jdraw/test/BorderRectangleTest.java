package jdraw.test;

import jdraw.figures.Rect;
import jdraw.figures.decorators.BorderDecorator;
import jdraw.framework.Figure;
import org.junit.jupiter.api.BeforeEach;

public class BorderRectangleTest {
    private Figure f;
    private int cnt;

    @BeforeEach
    public void setUp() {
        this.f = new BorderDecorator(new Rect(10, 10));
        this.cnt = 0;

    }
}
