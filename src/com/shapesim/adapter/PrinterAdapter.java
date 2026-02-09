
package com.shapesim.adapter;

public class PrinterAdapter {
    private LegacyPrinter legacyPrinter = new LegacyPrinter();

    public void print(String msg) {
        legacyPrinter.printOld(msg);
    }
}
