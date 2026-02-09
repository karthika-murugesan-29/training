
package com.shapesim.strategy;

public class SimpleDrawStrategy implements DrawStrategy {
    public void apply(String shapeName) {
        System.out.println("Simple drawing style for " + shapeName);
    }
}
