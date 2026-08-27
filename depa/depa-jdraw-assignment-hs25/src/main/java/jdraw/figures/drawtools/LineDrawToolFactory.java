package jdraw.figures.drawtools;

import jdraw.figures.LineTool;
import jdraw.framework.DrawContext;
import jdraw.framework.DrawTool;

public class LineDrawToolFactory extends AbstractDrawToolFactory {
    @Override
    public DrawTool createTool(DrawContext context) {
        return new LineTool(context);
    }
}
