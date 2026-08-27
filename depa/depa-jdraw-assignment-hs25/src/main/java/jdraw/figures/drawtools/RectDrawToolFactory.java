package jdraw.figures.drawtools;

import jdraw.figures.RectTool;
import jdraw.framework.DrawContext;
import jdraw.framework.DrawTool;

public class RectDrawToolFactory extends AbstractDrawToolFactory {
    @Override
    public DrawTool createTool(DrawContext context) {
        return new RectTool(context);
    }
}
