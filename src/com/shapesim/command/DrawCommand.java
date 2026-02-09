
package com.shapesim.command;

import com.shapesim.shapes.Shape;
import com.shapesim.strategy.DrawStrategy;

public class DrawCommand implements Command {
    private Shape shape;
    private DrawStrategy strategy;

    public DrawCommand(Shape shape, DrawStrategy strategy) {
        this.shape = shape;
        this.strategy = strategy;
    }

    public void execute() {
        shape.draw();
        strategy.apply(shape.getName());
    }
}
