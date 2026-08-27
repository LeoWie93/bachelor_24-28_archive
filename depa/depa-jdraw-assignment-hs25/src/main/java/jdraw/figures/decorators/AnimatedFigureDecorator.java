package jdraw.figures.decorators;

import jdraw.framework.Figure;

public class AnimatedFigureDecorator extends AbstractDecorator {

    public AnimatedFigureDecorator(Figure inner) {
        super(inner);
        Thread t = new Thread(() -> {
            int count = 0;
            while (true) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                count++;
                if (count <= 50) {
                    move(2, 2);
                } else if (count <= 100) {
                    move(2, -2);
                } else if (count <= 150) {
                    move(-2, -2);
                } else if (count <= 200) {
                    move(-2, 2);
                } else {
                    count = 0;
                }
            }
        });
        t.start();
    }
}
