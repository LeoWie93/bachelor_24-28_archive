package patterns.observer.cycle;

import java.awt.Color;

public class RedSlider extends Observable implements Observer {

    private int value;

    public RedSlider(ColorModel model) {
        this.value = model.getColor().getRed();
        model.addObserver(this);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        System.out.println("RedSlider.setValue");
        this.value = value;
        this.notifyObservers(value);
    }

    @Override
    public void update(Observable source, Object arg) {
        System.out.println("model changed its color => adjust slider value");
        setValue(((Color) arg).getRed());
    }

}
