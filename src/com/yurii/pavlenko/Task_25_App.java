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

