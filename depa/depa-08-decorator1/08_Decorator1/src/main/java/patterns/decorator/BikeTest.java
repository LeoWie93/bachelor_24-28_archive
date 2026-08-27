package patterns.decorator;

import java.awt.*;

public class BikeTest {

    public static void main(String[] args) {
        Bike bike = new CityBike();
        Bike bikeWithLight = new LightDecorator(bike);

        bikeWithLight.draw(null);
        System.out.println(bikeWithLight.getPrice());
    }

}
