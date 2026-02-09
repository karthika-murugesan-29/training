
package com.shapesim.factory;

import com.shapesim.shapes.*;
import java.util.Random;

public class ShapeFactory {
    private static final Random random = new Random();

    public static Shape createRandomShape() {
        int r = random.nextInt(3);
        switch (r) {
            case 0: return new Circle();
            case 1: return new Rectangle();
            default: return new Triangle();
        }
    }
}
