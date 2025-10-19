/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.groupf.q4_c;

/**
 *
 * @author osama
 */

   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author osama
 */
import java.util.Scanner;

        

class AccommodationArea {
    private String name;
    private int occupants;
    private boolean[] lights = new boolean[3];

    public AccommodationArea(String name) {
        this.name = name;
        this.occupants = 0;
        for (int i = 0; i < 3; i++) {
            lights[i] = false;
        }
    }

    public String getName() {
        return name;
    }

    public int getOccupants() {
        return occupants;
    }

    public void addOccupants(int n) {
        if (n > 0) occupants += n;
    }

    public void removeOccupants(int n) {
        if (n > 0) occupants = Math.max(0, occupants - n);
    }

    public boolean switchOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
            return true;
        }
        return false;
    }

    public boolean switchOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
            return true;
        }
        return false;
    }

    public String getLightStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append("Light ").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append("  ");
        }
        return sb.toString();
    }

    public void reportStatus() {
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        System.out.println(getLightStatus());
    }
}

public class  Q1_c{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccommodationArea gymArea = new AccommodationArea("Gym");
        AccommodationArea swimmingArea = new AccommodationArea("Swimming");
        AccommodationArea activeArea = null;

        while (true) {
            System.out.println("\t\tMenu:");
            System.out.println("S  Select active area (G = Gym, P = Swimming)");
            System.out.println("W  Add occupants");
            System.out.println("X  Remove occupants");
            System.out.println("Y  Switch ON a light (1-3)");
            System.out.println("Z  Switch OFF a light (1-3)");
            System.out.println("R  Report status");
            System.out.println("Q  Quit");
            System.out.print("Enter option: ");
            String option = sc.nextLine().trim().toUpperCase();

            switch (option) {
                case "S":
                    while (true) {
                        System.out.print("Select active area (G = Gym, P = Swimming): ");
                        String areaChoice = sc.nextLine();
                        if (areaChoice.equals("G")||areaChoice.equals("g")) {
                            activeArea = gymArea;
                            System.out.println("Gym selected.");
                            break;
                        } else if (areaChoice.equals("P")||areaChoice.equals("p")) {
                            activeArea = swimmingArea;
                            System.out.println("Swimming selected.");
                            break;
                        } else {
                            System.out.println("Invalid area. Please enter G or P.");
                        }
                    }
                    break;

                case "W":
                    if (activeArea == null) {
                        System.out.println("No active area selected. Use S to select an area first.");
                        break;
                    }
                    int addNum = promptForPositiveInt(sc, "Enter number of occupants to add: ");
                    activeArea.addOccupants(addNum);
                    System.out.println(addNum + " occupants added to " + activeArea.getName() + ".");
                    break;

                case "X":
                    if (activeArea == null) {
                        System.out.println("No active area selected. Use S to select an area first.");
                        break;
                    }
                    int remNum = promptForPositiveInt(sc, "Enter number of occupants to remove: ");
                    int before = activeArea.getOccupants();
                    activeArea.removeOccupants(remNum);
                    int removed = before - activeArea.getOccupants();
                    System.out.println(removed + " occupants removed from " + activeArea.getName() + ".");
                    break;

                case "Y":
                    if (activeArea == null) {
                        System.out.println("No active area selected. Use S to select an area first.");
                        break;
                    }
                    int lightOn = promptForLightNumber(sc, "Enter light number to switch ON (1-3): ");
                    activeArea.switchOnLight(lightOn);
                    System.out.println("Light " + lightOn + " switched ON in " + activeArea.getName() + ".");
                    break;

                case "Z":
                    if (activeArea == null) {
                        System.out.println("No active area selected. Use S to select an area first.");
                        break;
                    }
                    int lightOff = promptForLightNumber(sc, "Enter light number to switch OFF (1-3): ");
                    activeArea.switchOffLight(lightOff);
                    System.out.println("Light " + lightOff + " switched OFF in " + activeArea.getName() + ".");
                    break;

                case "R":
                    if (activeArea == null) {
                        System.out.println("No active area selected. Use S to select an area first.");
                        break;
                    }
                    activeArea.reportStatus();
                    break;

                case "Q":
                    System.out.println("Exiting program.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Please enter a valid menu option.");
            }
        }
    }

    private static int promptForPositiveInt(Scanner sc, String prompt) {
        int num = -1;
        while (num < 0) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                num = Integer.parseInt(input);
                if (num < 0) {
                    System.out.println("Number must be zero or positive.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
        return num;
    }
    private static int promptForLightNumber(Scanner sc, String prompt) {
        int light = -1;
        while (light < 1 || light > 3) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                light = Integer.parseInt(input);
                if (light < 1 || light > 3) {
                    System.out.println("Invalid light number. Enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
        return light;
    }
}
    

