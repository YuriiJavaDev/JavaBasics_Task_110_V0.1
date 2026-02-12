package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.SpecFormatter;

/**
 * DesignBureau: Simulates the design office where parameters are set.
 */
public class DesignBureau {
    public static void startDesigning() {
        // First rectangle specs (5x10)
        SpecFormatter.printRectangleSpecs(5, 10);

        // Second rectangle specs (3x7)
        SpecFormatter.printRectangleSpecs(3, 7);

        // Third rectangle specs (12x4)
        SpecFormatter.printRectangleSpecs(12, 4);

        System.out.println("----------------------------------------");
    }
}