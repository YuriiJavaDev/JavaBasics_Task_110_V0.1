package com.yurii.pavlenko.format;

import com.yurii.pavlenko.print.OutputDevice;

/**
 * SpecFormatter: Formats rectangle dimensions into readable strings.
 */
public class SpecFormatter {
    public static void printRectangleSpecs(int rectangleWidth, int rectangleHeight) {
        // Decoration line for visual separation
        String separator = "----------------------------------------";
        // Formatting the specification string
        String specs = "Rectangle specs: width = " + rectangleWidth + ", height = " + rectangleHeight;

        // Sending to output
        OutputDevice.show(separator);
        OutputDevice.show(specs);

    }
}