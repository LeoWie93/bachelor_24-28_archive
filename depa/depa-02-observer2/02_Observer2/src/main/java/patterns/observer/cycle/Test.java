package patterns.observer.cycle;

import java.awt.Color;

public class Test {

    public static void main(String[] args) throws Exception {
        final ColorModel model = new ColorModel(Color.black);
        final RedSlider slider = new RedSlider(model);

        slider.addObserver(new Observer() {
            @Override
            public void update(Observable source, Object arg) {
                System.out.println("someone changed the slider value => adjust the color model");
                Color current = model.getColor();
                model.setColor(new Color((int) arg, current.getGreen(), current.getBlue()));
            }
        });

        model.setColor(Color.gray);
        System.out.println("model red value = " + model.getColor().getRed());
        System.out.println("redSlider value = " + slider.getValue());
        System.out.println();

        slider.setValue(44);
        System.out.println("model red value = " + model.getColor().getRed());
        System.out.println("redSlider value = " + slider.getValue());
    }

}
