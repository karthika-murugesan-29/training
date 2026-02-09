
package com.shapesim;

import com.shapesim.factory.ShapeFactory;
import com.shapesim.shapes.Shape;
import com.shapesim.decorator.ColorDecorator;
import com.shapesim.strategy.*;
import com.shapesim.command.*;
import com.shapesim.observer.*;
import com.shapesim.adapter.PrinterAdapter;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Observer logger = new ConsoleLogger();
        PrinterAdapter adapter = new PrinterAdapter();

        for (int i = 0; i < 5; i++) {
            Shape shape = ShapeFactory.createRandomShape();

            if (random.nextBoolean()) {
                shape = new ColorDecorator(shape, "Red");
            }

            DrawStrategy strategy = random.nextBoolean() ? 
                new SimpleDrawStrategy() : new FancyDrawStrategy();

            Command drawCommand = new DrawCommand(shape, strategy);
            drawCommand.execute();

            logger.update(shape.getName() + " drawn");
            adapter.print("Printed via adapter");

            System.out.println("----------------------");
        }
    }
}
