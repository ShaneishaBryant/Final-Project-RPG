import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class CharacterGenerator {
    //centralizes the labels for all 5 settable stats
    private static final String[] STAT_NAMES = {
            "Accuracy",
            "Attack",
            "Physical Defense",
            "Magical Defense",
            "Speed"
    };

    //collect the character's name and lets the user choose one of the four classes
    public static Character createCharacter(Scanner scanner, Random rng, List<Character> loadedCharacters) {
        String name = promptNonEmptyString(scanner, "Let's create your character. Type the characters name: ");
        System.out.println("Choose a Sailor Class: ");
        System.out.println("1 - Dream Moon");
        System.out.println("2 - Stars Moon");
        System.out.println("3 - Infinity Moon");
        System.out.println("4 - Black Moon");


        int classChoice = promptIntInRange(scanner, ">> ", 1, 4);
        Character character = buildCharacter(classChoice, name, rng);

        //rolls 5 random numbers and creates 'used' boolean array to track slots - single roll can't be used in two slots
        List<Integer> rolledPool = new ArrayList<>();
        for (int i = 0; i < STAT_NAMES.length; i++) {
            rolledPool.add(rng.nextInt(10) + 1);

        }

        boolean[] used = new boolean[rolledPool.size()];
        int[] assignedStats = new int[STAT_NAMES.length];

        //steps through each of the 5 stats and shows only unused pool slots stores in 'assignedStats[statIdx]
        for (int statIdx = 0; statIdx < STAT_NAMES.length; statIdx++) {
            int pick = promptUnusedPoolIndex(scanner, rolledPool.size(), used, STAT_NAMES[statIdx]);
            assignedStats[statIdx] = rolledPool.get(pick - 1);
            used[pick - 1] = true;
        }

        //instantiating characters
        //creating the concrete class, assigning all 5 rolled values to a matching stat setter, and adds character to 'loadedCharacter' and returns it
        character.setAccuracy(assignedStats[0]);
        character.setAttack(assignedStats[1]);
        character.setPhysicalDefense(assignedStats[2]);
        character.setMagicalDefense(assignedStats[3]);
        character.setSpeed(assignedStats[4]);

        if (loadedCharacters != null) {
            loadedCharacters.add(character);
        }
        System.out.println("=====CHARACTER CREATED=====");
        System.out.println(character);
        return character;
    }

        // Maps the user's choice to the matching subclass constructor
        private static Character buildCharacter(int classChoice, String name, Random rng) {
            return switch (classChoice) {
                case 1 -> new Dream(name, rng);
                case 2 -> new Stars(name, rng);
                case 3 -> new Infinity(name, rng);
                default -> new BlackMoon(name, rng);
            };
        }


        private static int promptUnusedPoolIndex(
                Scanner scanner,
                int poolSize,
                boolean[] used,
                String statName
        ) {
            while (true) {
                int choice = promptIntInRange(
                        scanner,
                        "Pick a slot (1-" + poolSize + ") for " + statName + ": ",
                        1,
                        poolSize
                );
                if (!used[choice - 1]) {
                    return choice;
                }
                System.out.println("That rolled number has already been used. Choose another.");
            }
        }


        // Loops until the user enters non-blank text
        private static String promptNonEmptyString(Scanner scanner, String prompt) {
            while (true) {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                if (!input.isEmpty()) {
                    return input;
                }
                System.out.println("Input cannot be blank. Please try again.");
            }
        }

        // Reads a whole line, parses an int safely, and enforces [min, max] bounds
        private static int promptIntInRange(Scanner s, String prompt, int min, int max) {
            while (true) {
                System.out.print(prompt);
                String line = s.nextLine().trim();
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