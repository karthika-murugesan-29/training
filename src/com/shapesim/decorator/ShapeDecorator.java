
package com.shapesim.decorator;

import com.shapesim.shapes.Shape;

public abstract class ShapeDecorator implements Shape {
    protected Shape decoratedShape;

    public ShapeDecorator(Shape shape) {
        this.decoratedShape = shape;
    }

    public String getName() {
        return decoratedShape.getName();
    }
}
