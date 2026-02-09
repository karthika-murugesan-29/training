
package com.shapesim.observer;

public class ConsoleLogger implements Observer {
    public void update(String message) {
        System.out.println("[Logger] " + message);
    }
}
