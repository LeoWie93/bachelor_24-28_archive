package jdraw.figures.drawtools;

import jdraw.framework.DrawToolFactory;

public abstract class AbstractDrawToolFactory implements DrawToolFactory {
    private String name;
    private String iconName;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getIconName() {
        return this.iconName;
    }

    @Override
    public void setIconName(String name) {
        this.iconName = name;
    }
}
