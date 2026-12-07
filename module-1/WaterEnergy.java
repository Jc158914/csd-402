/*
 * Name: Juan Cardenas
 * Date: December 6, 2026
 * Assignment: Module 1.3
 * Description: This program calculates the energy needed
 * to heat water from an initial to a final temperature.
 * Attribution: ChatGPT assisted with code development
 * and documentation.
 */

import java.util.Scanner;

public class WaterEnergy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter the water mass.
        System.out.print("Enter the amount of water in kilograms: ");
        double waterMass = input.nextDouble();

        // Prompt the user to enter the initial temperature.
        System.out.print("Enter the initial temperature in Celsius: ");
        double initialTemperature = input.nextDouble();

        // Prompt the user to enter the final temperature.
        System.out.print("Enter the final temperature in Celsius: ");
        double finalTemperature = input.nextDouble();

        // Calculate the energy needed to heat the water.
        double Q = waterMass * (finalTemperature - initialTemperature) * 4184;

        // Display the energy needed in Joules.
        System.out.println("The energy needed is " + Q + " Joules.");

        input.close();
    }
}