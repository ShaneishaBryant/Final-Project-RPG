import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class CharacterGenerator {
    private static final String[] STAT_NAMES = {
            "Accuracy",
            "Attack",
            "Physical Defense",
            "Magical Defense",
            "Speed"
    };


    public static Character createCharacter(Scanner scanner, Random rng, List<Character> loadedCharacters) {
        String name = promptNonEmptyString(scanner, "Enter character name: ");
        System.out.println("Select a class: ");
        System.out.println("1 - Dream Arc");
        System.out.println("2 - Stars Arc");
        System.out.println("3 - Infinity Arc");
        System.out.println("4 - Black Moon Arc");
        int classChoice = promptIntInRange(scanner, ">> ", 1, 4);


        List<Integer> rolledPool = new ArrayList<>();
        boolean[] used = new boolean[STAT_NAMES.length];
        for (int i = 0; i < STAT_NAMES.length; i++) {
            rolledPool.add(rng.nextInt(10) + 1);
        }

        int[] assignedStats = new int[STAT_NAMES.length];
        System.out.println("\nRolled numbers: " + rolledPool);
        System.out.println("Assign each rolled number to a different stat:");

        for (int statIdx = 0; statIdx < STAT_NAMES.length; statIdx++) {
            printAvailablePool(rolledPool, used);
            int pick = promptIntInRange(
                    scanner,
                    "Slot for " + STAT_NAMES[statIdx] + " (1-" + rolledPool.size() + "): ",
                    1,
                    rolledPool.size()
            ) - 1;

            while (used[pick]) {
                System.out.println("Slot " + (pick + 1) + " is already used. Pick another slot.");
                pick = promptIntInRange(scanner, "Slot for " + STAT_NAMES[statIdx] + " (1-" + rolledPool.size() + "): "
                        , 1, rolledPool.size()) - 1;
            }

            used[pick] = true;
            assignedStats[statIdx] = rolledPool.get(pick);
        }

        Character created = buildCharacter(classChoice, name, rng);
        created.setAccuracy(assignedStats[0]);
        created.setAttack(assignedStats[1]);
        created.setPhysicalDefense(assignedStats[2]);
        created.setMagicalDefense(assignedStats[3]);
        created.setSpeed(assignedStats[4]);

        loadedCharacters.add(created);
        System.out.println("Added " + created + " to loadedCharacters.");
        return created;
    }

    private static Character buildCharacter(int classChoice, String name, Random rng){
        return switch (classChoice){
            case 1 -> new Dream(name, rng);
            case 2 -> new Stars(name, rng);
            case 3 -> new Infinity(name, rng);
            default -> new BlackMoon(name, rng);
        };
    }

    private static void printAvailablePool(List<Integer> pool, boolean[] used){
        StringBuilder sb = new StringBuilder("Available numbers: ");
        for (int i = 0; i < pool.size(); i++) {
            if (!used[i]) {
                sb.append("[").append(i + 1).append(": ").append(pool.get(i)).append("] ");
            }
        }
            System.out.println(sb.toString().trim());
        }

    private static String promptNonEmptyString(Scanner scanner, String prompt){
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            if(!input.isEmpty()){
                return input;
            }
            System.out.println("Input cannot be blank. Please try again.");
        }
    }

    private static int promptIntInRange(Scanner s, String prompt, int min, int max){
        while (true){
            System.out.println(prompt);
            String line = s.nextLine().trim();
            try{
                int value = Integer.parseInt(line);
                if (value >= min && value <= max){
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + " . ");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }
}
