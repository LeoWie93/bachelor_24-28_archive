package jdraw.figures.drawtools;

import jdraw.figures.OvalTool;
import jdraw.framework.DrawContext;
import jdraw.framework.DrawTool;

public class OvalDrawToolFactory extends AbstractDrawToolFactory {
    @Override
    public DrawTool createTool(DrawContext context) {
        return new OvalTool(context);
    }
}
