# Shape Designer Tool (JavaBasics_Task_110_V0.1)

## 📖 Description
This project provides a professional tool for engineers and designers to quickly verify rectangular object parameters. It demonstrates the reuse of static methods with different arguments and showcases clean architectural separation into specialized packages.

## 📋 Requirements Compliance
**Implement a modular rectangle specification tool with multiple test cases.**

**Requirements:**
- Create class `ShapeDesigner` with the main entry point.
- Implement static method `printRectangleSpecs` taking `width` and `height`.
- Output format: "Rectangle specs: width = [W], height = [H]".
- Invoke the method three times with parameters: (5, 10), (3, 7), and (12, 4).
- Use a multi-package structure (runner, init, format, print).

## 🚀 Architectural Stack
- **Modular Packaging**: Decoupling logic into `runner`, `init`, `format`, and `print` layers.
- **Method Reusability**: Executing the same logic with varying state inputs from the `DesignBureau`.

## 🏗️ Implementation Details
- **Batch Processing**: The `DesignBureau` handles the sequence of calls, simulating a real-world design workflow.
- **Encapsulated Output**: `OutputDevice` abstracts the console interactions, keeping the formatter pure.

## 📋 Expected result
```text
----------------------------------------
Rectangle specs: width = 5, height = 10
----------------------------------------
Rectangle specs: width = 3, height = 7
----------------------------------------
Rectangle specs: width = 12, height = 4
----------------------------------------
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │    └── ShapeDesignerApp.java # Application Entry
                    ├── init/
                    │    └── DesignBureau.java  # Call Orchestration
                    ├── format/
                    │    └── SpecFormatter.java # String Formatting
                    └── print/
                         └── OutputDevice.java  # Console Printing

Code
```java
package com.yurii.pavlenko.runner;

import com.yurii.pavlenko.init.DesignBureau;

public class ShapeDesignerApp {
    public static void main(String[] args) {
        DesignBureau.startDesigning();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
