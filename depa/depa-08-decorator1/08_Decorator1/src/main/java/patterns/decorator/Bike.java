package patterns.decorator;

import java.awt.Graphics;

interface Bike {
    double getPrice();

    void draw(Graphics g);
}

class CityBike implements Bike {

    @Override
    public double getPrice() {
        return 1490;
    }

    @Override
    public void draw(Graphics g) {
        System.out.println("Drawing CityBike");
    }

}
