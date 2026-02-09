
package com.shapesim.decorator;

import com.shapesim.shapes.Shape;

public class ColorDecorator extends ShapeDecorator {
    private String color;

    public ColorDecorator(Shape shape, String color) {
        super(shape);
        this.color = color;
    }

    public void draw() {
        decoratedShape.draw();
        System.out.println("Adding Color: " + color);
    }
}
