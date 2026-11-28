import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rng = new Random();
        List<Character> loadedCharacters = new ArrayList<>();
        Character activeCharacter = null;

        System.out.println("======Welcome to the Sailor Moon Character Manager!=======");

        boolean running = true;
        while (running) {
            System.out.println();
            if (activeCharacter == null) {
                System.out.println("        There are no characters selected.");
            } else {
                System.out.println("====CURRENT CHARACTER SELECTED====");
                System.out.println("You have selected " + activeCharacter.getName()
                        + " from the " + activeCharacter.getClassName() + " Moon.");
            }

            System.out.println();
            System.out.println("Press 1 - to Create a New Character, 2 - to Select an Existing Character,");
            System.out.println("3 - to Load Characters From File, 4 - to Save Characters to File,");
            System.out.println("5 - to Perform an Action, 6 - to View Character Stats, or 7 to Exit.");

            int choice = promptIntInRange(scanner, ">> ", 1, 7);


            switch (choice) {
                case 1:
                    Character created = CharacterGenerator.createCharacter(scanner, rng, loadedCharacters);
                    if (created != null) {
                        activeCharacter = created;
                        System.out.println();
                    }
                    break;

                case 2:
                    if (loadedCharacters.isEmpty()) {
                        System.out.println("No characters available. Create or load one first.");
                    } else {
                        for (int i = 0; i < loadedCharacters.size(); i++) {
                            Character c = loadedCharacters.get(i);
                            System.out.println((i + 1) + " - " + c.getName() + " (" + c.getClassName() + ")");
                        }
                        int pick = promptIntInRange(scanner, "Choose a character: ", 1, loadedCharacters.size());
                        activeCharacter = loadedCharacters.get(pick - 1);
                        System.out.println();
                    }
                    break;

                case 3:
                    int oldCount = loadedCharacters.size();
                    CharacterFileManager.loadCharacters(scanner, rng, loadedCharacters);
                    if (activeCharacter == null && loadedCharacters.size() > oldCount) {
                        activeCharacter = loadedCharacters.get(oldCount);
                    }
                    break;

                case 4:
                    CharacterFileManager.savedCharacters(scanner, loadedCharacters);
                    break;

                case 5:
                    if (activeCharacter == null) {
                        System.out.println("There are no characters selected. Create or select one first.");
                    } else {
                        runActionMenu(scanner, activeCharacter);
                    }
                    break;

                case 6:
                    if (loadedCharacters.isEmpty()) {
                        System.out.println("No characters available to view.");
                    } else {
                        Character target = activeCharacter;
                        if (target == null) {
                            for (int i = 0; i < loadedCharacters.size(); i++) {
                                Character c = loadedCharacters.get(i);
                                System.out.println((i + 1) + " - " + c.getName() + " (" + c.getClassName() + ")");
                            }
                            int pick = promptIntInRange(scanner, "Choose a character: ", 1, loadedCharacters.size());
                            target = loadedCharacters.get(pick - 1);
                        }
                        System.out.println("====CHARACTER STATS====");
                        System.out.println("Stats for: " + target.getName() + " (" + target.getClassName() + " Moon Class):");
                        System.out.println("Accuracy: " + target.getAccuracy());
                        System.out.println("Attack: " + target.getAttack());
                        System.out.println("Physical Defense: " + target.getPhysicalDefense());
                        System.out.println("Magical Defense: " + target.getMagicalDefense());
                        System.out.println("Speed: " + target.getSpeed());
                    }
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
            }
        }

        scanner.close();
    }

    private static void runActionMenu(Scanner scanner, Character activeCharacter) {
        boolean doingActions = true;
        while (doingActions) {
            System.out.println("What would you like to do?");
            System.out.println("1 - roll for attack");
            System.out.println("2 - roll for damage");
            System.out.println("3 - roll for physical save");
            System.out.println("4 - roll for magical save");
            System.out.println("5 - go back to main menu");

            int action = promptIntInRange(scanner, ">> ", 1, 5);
            switch (action) {
                case 1:
                    System.out.println(activeCharacter.rollAttack());
                    break;
                case 2:
                    System.out.println(activeCharacter.rollDamage());
                    break;
                case 3:
                    System.out.println(activeCharacter.rollPhysicalDefense());
                    break;
                case 4:
                    System.out.println(activeCharacter.rollMagicalDefense());
                    break;
                case 5:
                    doingActions = false;
                    break;
            }
        }
    }

    private static int promptIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}