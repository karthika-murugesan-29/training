
package com.shapesim.strategy;

public class FancyDrawStrategy implements DrawStrategy {
    public void apply(String shapeName) {
        System.out.println("Fancy drawing style for " + shapeName);
    }
}
