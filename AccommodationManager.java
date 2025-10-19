package mi.accommodationmanager;

import java.util.Scanner;

class Area {
    private String name;
    private int occupants;
    private boolean[] lights = new boolean[3]; // lights 1–3

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public String getName() {
        return name;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n); // never below zero
    }

    public void switchLightOn(int lightNum) {
        lights[lightNum - 1] = true;
    }

    public void switchLightOff(int lightNum) {
        lights[lightNum - 1] = false;
    }

    public void reportStatus() {
        System.out.println("\n=== STATUS REPORT ===");
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        System.out.print("Lights: ");
        for (int i = 0; i < lights.length; i++) {
            System.out.print((i + 1) + "=" + (lights[i] ? "ON " : "OFF "));
        }
        System.out.println("\n=====================\n");
    }
}

public class AccommodationManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Area gymArea = new Area("Gym");
        Area swimmingArea = new Area("Swimming");
        Area activeArea = gymArea; // Default active area

        boolean running = true;

        while (running) {
            System.out.println("\n=== ACCOMMODATION CONTROL MENU ===");
            System.out.println("S - Select Active Area (G=Gym, P=Swimming)");
            System.out.println("W - Add Occupants");
            System.out.println("X - Remove Occupants");
            System.out.println("Y - Switch ON Light (1-3)");
            System.out.println("Z - Switch OFF Light (1-3)");
            System.out.println("R - Report Status");
            System.out.println("Q - Quit");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select Area (G=Gym, P=Swimming): ");
                    String areaChoice = scanner.nextLine().trim().toUpperCase();
                    if (areaChoice.equals("G")) {
                        activeArea = gymArea;
                        System.out.println("Active area set to Gym.");
                    } else if (areaChoice.equals("P")) {
                        activeArea = swimmingArea;
                        System.out.println("Active area set to Swimming.");
                    } else {
                        System.out.println("Invalid area choice.");
                    }
                    break;

                case "W":
                    int addNum = getValidInteger(scanner, "Enter number of occupants to ADD: ");
                    activeArea.addOccupants(addNum);
                    System.out.println(addNum + " occupants added to " + activeArea.getName());
                    break;

                case "X":
                    int removeNum = getValidInteger(scanner, "Enter number of occupants to REMOVE: ");
                    activeArea.removeOccupants(removeNum);
                    System.out.println(removeNum + " occupants removed from " + activeArea.getName());
                    break;

                case "Y":
                    int lightOn = getValidLight(scanner, "Enter light number (1-3) to switch ON: ");
                    activeArea.switchLightOn(lightOn);
                    System.out.println("Light " + lightOn + " switched ON in " + activeArea.getName());
                    break;

                case "Z":
                    int lightOff = getValidLight(scanner, "Enter light number (1-3) to switch OFF: ");
                    activeArea.switchLightOff(lightOff);
                    System.out.println("Light " + lightOff + " switched OFF in " + activeArea.getName());
                    break;

                case "R":
                    activeArea.reportStatus();
                    break;

                case "Q":
                    System.out.println("Exiting system. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    // --- Helper Methods ---
    private static int getValidInteger(Scanner scanner, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            try {
                num = Integer.parseInt(scanner.nextLine());
                if (num < 0) {
                    System.out.println("Please enter a positive integer.");
                } else {
                    return num;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
    }

    private static int getValidLight(Scanner scanner, String prompt) {
        int num;
        while (true) {
            System.out.print(prompt);
            try {
                num = Integer.parseInt(scanner.nextLine());
                if (num >= 1 && num <= 3) {
                    return num;
                } else {
                    System.out.println("Invalid light number. Enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer 1-3.");
            }
        }
    }
}

