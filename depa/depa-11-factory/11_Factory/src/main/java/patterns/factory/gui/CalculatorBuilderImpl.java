package patterns.factory.gui;

import patterns.factory.gui.Components.Frame;

public class CalculatorBuilderImpl implements CalculatorBuilder {

    private ComponentStrategy strategy;
    private String title;

    // gets the strategy via Dependency Inection
    public void setComponentFactory(ComponentStrategy fact) {
        this.strategy = fact;
    }

    public void setComponentTitle(String title) {
        this.title = title;
    }

    // is our main code which uses said strategy
    public Frame newCalculatorFrame() {
        Frame f = this.strategy.newFrame(this.title);
        final Components.Field x = this.strategy.newField(10, true);
        final Components.Field y = this.strategy.newField(10, true);
        final Components.Field sum = this.strategy.newField(10, false);
        Components.Button b = this.strategy.newButton("Compute",
                source -> {
                    int ix = Integer.parseInt(x.getText());
                    int iy = Integer.parseInt(y.getText());
                    sum.setText("" + (ix + iy));
                }
        );
        f.setGrid(4, 2);
        f.add(this.strategy.newLabel("x"));
        f.add(x);
        f.add(this.strategy.newLabel("y"));
        f.add(y);
        f.add(this.strategy.newLabel("Summe"));
        f.add(sum);
        f.add(b);
        return f;
    }

}
