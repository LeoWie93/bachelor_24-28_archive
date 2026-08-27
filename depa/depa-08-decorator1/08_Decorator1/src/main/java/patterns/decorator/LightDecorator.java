package patterns.decorator;

import java.awt.Graphics;

class LightDecorator implements Bike {
    private final Bike inner;

    public LightDecorator(Bike b) {
        this.inner = b;
    }

    @Override
    public double getPrice() {
        return inner.getPrice() + 89;
    }

    @Override
    public void draw(Graphics g) {
        inner.draw(g);
        System.out.println("Add ligths to bike");
    }

}
