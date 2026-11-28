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

        boolean running = true;
        while (running) {
            printMainMenu(activeCharacter);
            int choice = promptIntInRange(scanner, ">> ", 1, 7);

            switch (choice) {
                case 1:
                    Character created = CharacterGenerator.createCharacter(scanner, rng, loadedCharacters);
                    if (created != null) {
                        activeCharacter = created;
                        System.out.println("Active character: " + activeCharacter.getName()
                                + " (" + activeCharacter.getClassName() + ")");
                    }
                    break;

                case 2:
                    activeCharacter = selectCharacter(scanner, loadedCharacters, activeCharacter);
                    break;

                case 3:
                    int beforeCount = loadedCharacters.size();
                    CharacterFileManager.loadCharacters(scanner, rng, loadedCharacters);
                    if (activeCharacter == null && loadedCharacters.size() > beforeCount) {
                        activeCharacter = loadedCharacters.get(beforeCount);
                        System.out.println("Active character: " + activeCharacter.getName()
                                + " (" + activeCharacter.getClassName() + ")");
                    }
                    break;

                case 4:
                    CharacterFileManager.savedCharacters(scanner, loadedCharacters);
                    break;

                case 5:
                    performActionMenu(scanner, activeCharacter);
                    break;

                case 6:
                    displayCharacterStats(scanner, loadedCharacters, activeCharacter);
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
            }
        }

        scanner.close();
    }

    private static void printMainMenu(Character activeCharacter) {
        System.out.println("\nWelcome to Sailor Moon Manager (SMM)!");
        if (activeCharacter == null) {
            System.out.println("There are no characters selected.");
        } else {
            System.out.println("Selected character: " + activeCharacter.getName()
                    + " (" + activeCharacter.getClassName() + ")");
        }
        System.out.println("Press 1 - to create a new character, 2 - to select an existing character,");
        System.out.println("3 - to load characters from file, 4 - to save characters to file,");
        System.out.println("5 - to perform an action, 6 - to view character stats, or 7 to exit.");
    }

    private static Character selectCharacter(
            Scanner scanner,
            List<Character> loadedCharacters,
            Character currentActive
    ) {
        if (loadedCharacters == null || loadedCharacters.isEmpty()) {
            System.out.println("No characters in memory to select. Create or load a character first.");
            return currentActive;
        }

        printCharacterList(loadedCharacters);
        int pick = promptIntInRange(
                scanner,
                "Choose a character (1-" + loadedCharacters.size() + "): ",
                1,
                loadedCharacters.size()
        );
        Character chosen = loadedCharacters.get(pick - 1);
        System.out.println("Selected " + chosen.getName() + " (" + chosen.getClassName() + ").");
        return chosen;
    }

    private static void displayCharacterStats(
            Scanner scanner,
            List<Character> loadedCharacters,
            Character activeCharacter
    ) {
        if (loadedCharacters == null || loadedCharacters.isEmpty()) {
            System.out.println("No characters available to display.");
            return;
        }

        Character target = activeCharacter;
        if (target == null) {
            printCharacterList(loadedCharacters);
            int pick = promptIntInRange(
                    scanner,
                    "Choose a character to view stats (1-" + loadedCharacters.size() + "): ",
                    1,
                    loadedCharacters.size()
            );
            target = loadedCharacters.get(pick - 1);
        }

        System.out.println("\n--- Stats for " + target.getName() + " (" + target.getClassName() + ") ---");
        System.out.println("Accuracy:         " + target.getAccuracy());
        System.out.println("Attack:           " + target.getAttack());
        System.out.println("Physical Defense: " + target.getPhysicalDefense());
        System.out.println("Magical Defense:  " + target.getMagicalDefense());
        System.out.println("Speed:            " + target.getSpeed());
    }

    private static void printCharacterList(List<Character> loadedCharacters) {
        System.out.println("\nCharacters:");
        for (int i = 0; i < loadedCharacters.size(); i++) {
            Character c = loadedCharacters.get(i);
            System.out.println((i + 1) + " - " + c.getName() + " (" + c.getClassName() + ")");
        }
    }

    private static void performActionMenu(Scanner scanner, Character activeCharacter) {
        if (activeCharacter == null) {
            System.out.println("There are no characters selected. Create or select a character first.");
            return;
        }

        boolean inActionMenu = true;
        while (inActionMenu) {
            System.out.println("What would you like to do?");
            System.out.println("1 - roll for attack");
            System.out.println("2 - roll for damage");
            System.out.println("3 - roll for physical save");
            System.out.println("4 - roll for magical save");
            System.out.println("5 - go back to main menu");

            int actionChoice = promptIntInRange(scanner, ">> ", 1, 5);
            switch (actionChoice) {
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
                    inActionMenu = false;
                    break;
            }
        }
    }

    private static int promptIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }
}