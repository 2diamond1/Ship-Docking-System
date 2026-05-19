package DockingSystem;

import java.util.*;

public class Main {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static Port port = new Port("1");
    
    public static void main(String[] args) {

        // Initialize 5 docks
        String[] dockIDs = {"1", "2", "3", "4", "5"};
        double[] dockLengths = {150.0, 300.0, 240.0, 175.0, 325.0};
        for (int i = 0; i < dockIDs.length; i++) {
            port.addDock(new Dock(dockIDs[i], dockLengths[i]));
        }//end loop
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            running = handleUserChoice(choice);
        }//end menu loop    
        
    }//end main
    
    public static void displayMenu() {
        System.out.println("\n -- Ship Port Docking Management System --");
        System.out.println();
        System.out.println("   [1] All Ships");
        System.out.println("   [2] Ship Menu");
        System.out.println("   [3] Port and Docks");
        System.out.println("   [4] Docking History");
        System.out.println("   [5] Quit");
        System.out.println();
        System.out.print("Enter your choice (>): ");
    }//end displayMenu
    
    public static int getUserChoice() {
        // Loop to force user to pick a valid number as input
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid number.");
            System.out.print("(>): ");
            scanner.next();
        }
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consumes leftover newline (سيبك من ذا بس خليه ضروري)

        return choice;
    }//end getUserChoice
    
    public static boolean handleUserChoice(int choice) {
        switch (choice) {
            case 1 -> viewAllShips();
            case 2 -> shipMenu();
            case 3 -> viewPortAndDocks();
            case 4 -> viewDockingHistory();
            case 5 -> { return false; } // stops the loop
            default -> System.out.println("Invalid choice. Please try again.");
        }
        return true; // keeps the loop running
    }//end handleuserChoice
    
    public static void shipMenu() {
        boolean inShipMenu = true;
        while (inShipMenu) {
            displayShipMenu();
            int choice = getUserChoice();
            inShipMenu = handleShipMenuChoice(choice);
        }
    }//end shipMenu
    
    public static void displayShipMenu() {
        System.out.println("\n -- Ship Port Docking Management System --");
        System.out.println();
        System.out.println("    > Ship Menu");
        System.out.println("   [1] Add");
        System.out.println("   [2] Dock");
        System.out.println("   [3] Undock");
        System.out.println("   [4] Remove");
        System.out.println();
        System.out.print("Enter your choice (1-4, 0 to go back): ");
    }//end displayShipMenu
    
    public static boolean handleShipMenuChoice(int choice) {
        switch (choice) {
            case 1 -> addShip();
            case 2 -> dockShip();
            case 3 -> undockShip();
            case 4 -> removeShip();
            case 0 -> { return false; } // back to main menu
            default -> System.out.println("Invalid choice. Please try again.");
        }
        return true;
    }//end handleShipMenuChoice
    
    
    
}//end class