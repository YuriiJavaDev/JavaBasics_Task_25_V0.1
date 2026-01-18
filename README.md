# Clothing Advisor (JavaBasics_Task_25_V0.1)

## 📖 Description
This project simulates a simple weather assistant. It uses conditional branching to analyze temperature data and provide appropriate clothing recommendations.

The goal is to demonstrate the practical application of the `if-else` operator in decision-making algorithms based on environmental variables.

## 📋 Requirements Compliance
Task 25:
**Write a program that helps you choose clothes based on the temperature.**

**Requirements:**
- Declare an `int` variable named `currentTemperature` and assign it the value `-5`.
- Use the `if-else` operator to check the value of `currentTemperature`.
- If the temperature is less than `0`, display: `"Dress warmly, it's freezing outside!"`.
- If the temperature is `0` or higher, display: `"You can go in light clothes!"`.

## 🚀 Architectural Stack
- **Conditional Logic**: Efficient use of `if-else` for binary decision paths.
- **Clean Code Standards**: English-only naming, comments, and console outputs.

## 🏗️ Implementation Details
- **Variable Assignment**: Static initialization of `currentTemperature` as required.
- **English Localization**: All user-facing strings and developer comments are in English.

## 🛠 Features
* **Environmental Analysis**: Automated feedback based on numeric input.
* **Readable Output**: Formatted strings that are clear and informative.

## 📋 Standard Output Format
```text
Dress warmly, it's freezing outside!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_25_App.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_25_App: Weather-based Clothing Advisor.
 * Implements basic conditional logic to recommend clothing
 * based on the current temperature value.
 */
public class Task_25_App {
    public static void main(String[] args) {
        // Initialize current temperature as per requirements
        int currentTemperature = -5;

        // Check if the temperature is below freezing point
        if (currentTemperature < 0) {
            // Recommendation for cold weather
            System.out.println("Dress warmly, it's freezing outside!");
        } else {
            // Recommendation for mild/warm weather
            System.out.println("You can go in light clothes!");
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
