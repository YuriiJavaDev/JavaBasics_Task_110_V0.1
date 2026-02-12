package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DesignBureau;

/**
 * ShapeDesigner: Main entry point for the architectural tool.
 * Coordinates the display of various rectangle specifications.
 */
public class ShapeDesignerApp {
    public static void main(String[] args) {
        // Delegate the calls to the design bureau
        DesignBureau.startDesigning();
    }
}