package util;

import java.util.Scanner;

/**
 * Utility class for handling user input
 */
public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Get string input from user
     */
    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Get integer input from user
     */
    public static int getInteger(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
            }
        }
    }

    /**
     * Get double input from user
     */
    public static double getDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Get boolean input from user (yes/no)
     */
    public static boolean getBoolean(String prompt) {
        System.out.print(prompt + " (yes/no): ");
        String response = scanner.nextLine().toLowerCase();
        return response.equals("yes") || response.equals("y");
    }

    /**
     * Display a menu and get user choice
     */
    public static int getMenuChoice(String menuText, int minOption, int maxOption) {
        System.out.println(menuText);
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= minOption && choice <= maxOption) {
                    return choice;
                }
                System.out.print("Invalid choice! Please enter a number between " + minOption + " and " + maxOption + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a valid number: ");
            }
        }
    }

    /**
     * Display a message
     */
    public static void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Display a separator line
     */
    public static void displaySeparator() {
        System.out.println("========================================");
    }

    /**
     * Clear console (works on most terminals)
     */
    public static void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (InterruptedException | java.io.IOException e) {
            System.out.println("\n\n\n\n\n\n\n\n\n\n");
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Close scanner
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
