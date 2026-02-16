package com.thoughtworks.MarsRover;

import com.thoughtworks.MarsRover.controller.PlateauController;
import com.thoughtworks.MarsRover.domain.Plateau;
import com.thoughtworks.MarsRover.domain.RoverRobot;
import com.thoughtworks.MarsRover.service.MarsRoverService;
import com.thoughtworks.MarsRover.factory.ServiceFactory;
import java.io.File;
import java.util.Scanner;

/**
 * Main entry point for the Mars Rover application
 * Reads rover positions and commands from an input file and outputs final rover positions
 *
 * Usage: java Main <input_file_path>
 *
 * Input file format:
 * Line 1: Plateau upper-right coordinates (x y)
 * Line 2: First rover position (x y orientation)
 * Line 3: First rover commands (LRMLRM...)
 * Line 4: Second rover position (x y orientation)
 * Line 5: Second rover commands (LRMLRM...)
 *
 * Output: Final position and orientation of each rover (x y orientation)
 *
 * @author marianesfg
 * @version 1.0
 */
public class Main {
    /**
     * Main method to run the Mars Rover application
     * @param args command line arguments where args[0] is the input file path
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Main <input_file_path>");
            return;
        }

        try {
            File inputFile = new File(args[0]);
            Scanner scanner = new Scanner(inputFile);

            // 1. Read plateau dimensions (First line)
            if (!scanner.hasNextLine()) {
                System.err.println("Error: Input file is empty.");
                scanner.close();
                return;
            }

            String plateauLine = scanner.nextLine().trim();
            if (plateauLine.isEmpty()) {
                System.err.println("Error: First line with plateau dimensions is empty.");
                scanner.close();
                return;
            }

            String[] plateauParts = plateauLine.split(" ");
            if (plateauParts.length != 2) {
                System.err.println("Error: Plateau line must have exactly 2 coordinates.");
                scanner.close();
                return;
            }

            int plateauX = Integer.parseInt(plateauParts[0]);
            int plateauY = Integer.parseInt(plateauParts[1]);

            MarsRoverService service = ServiceFactory.getInstance().getMarsRoverService();
            service.createPlateau(plateauX, plateauY);

            while (scanner.hasNextLine()) {
                String positionLine = scanner.nextLine().trim();

                if (positionLine.isEmpty()) {
                    continue;
                }

                if (!scanner.hasNextLine()) {
                    System.err.println("Error: Missing commands for rover at position: " + positionLine);
                    break;
                }

                String commandsLine = scanner.nextLine().trim();

                try {
                    String[] positionParts = positionLine.split(" ");
                    if (positionParts.length != 3) {
                        System.err.println("Error: Robot position must have exactly 3 parts (x y orientation).");
                        continue;
                    }

                    int x = Integer.parseInt(positionParts[0]);
                    int y = Integer.parseInt(positionParts[1]);
                    char orientation = positionParts[2].charAt(0);

                    RoverRobot robot = service.deployRobot(x, y, orientation);
                    RoverRobot finalRobot = service.executeCommands(robot, commandsLine);

                    System.out.println(finalRobot.toString());
                } catch (NumberFormatException e) {
                    System.err.println("Error: Invalid number format in rover data: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.err.println("Error: " + e.getMessage());
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.err.println("Error processing input file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}