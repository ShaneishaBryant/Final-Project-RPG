import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class CharacterFileManager {
    public static void savedCharacters(Scanner scanner, List<Character> loadedCharacters) {
        if (loadedCharacters == null || loadedCharacters.isEmpty()) {
            System.out.println("There are no saved characters in memory.");
            return;
        }

        Path targetPath = promptSavePath(scanner);
        if (targetPath == null) {
            return;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(targetPath, StandardCharsets.UTF_8)) {
            for (Character c : loadedCharacters) {
                writer.write(serializeCharacter(c));
                writer.newLine();
            }
            System.out.println("Saved " + loadedCharacters.size() + " character(s) to " + targetPath.getFileName() + " . ");
        } catch (IOException e) {
            System.out.println("Could not save to file " + targetPath.getFileName() + " : " + e.getMessage());
        }
    }

    public static void loadCharacters(Scanner scanner, Random rng, List<Character> loadedCharacters) {
       if (loadedCharacters == null){
           System.out.println("Character list is unavailable.");
           return;
       }
        Path path = promptLoadPath(scanner);
        if (path == null){
           return;
       }

       if (!Files.exists(path) || !Files.isReadable(path)){
           System.out.println("File not found or cannot be read: " + path.getFileName());
           return;
       }

        int loadedCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");
                if (parts.length < 7) {
                    System.out.println("Skipping incomplete line: " + line);
                    continue;
                }

                String className = parts[0].trim();
                String name = parts[1].trim();
                if (className.isEmpty() || name.isEmpty()) {
                    System.out.println("Skipping line with missing class or name: " + line);
                    continue;
                }

                try {
                    int accuracy = Integer.parseInt(parts[2].trim());
                    int attack = Integer.parseInt(parts[3].trim());
                    int physicalDefense = Integer.parseInt(parts[4].trim());
                    int magicalDefense = Integer.parseInt(parts[5].trim());
                    int speed = Integer.parseInt(parts[6].trim());

                    Character character = createSubclassInstance(className, name, rng);
                    if (character == null) {
                        System.out.println("Skipping unknown class: " + className);
                        continue;
                    }

                    character.setAccuracy(accuracy);
                    character.setAttack(attack);
                    character.setPhysicalDefense(physicalDefense);
                    character.setMagicalDefense(magicalDefense);
                    character.setSpeed(speed);

                    loadedCharacters.add(character);
                    loadedCount++;
                } catch (NumberFormatException e) {
                    System.out.println("Skipping line with non-number stat: " + line);
                }
            }
            if (loadedCount == 0) {
                System.out.println("No valid characters loaded from " + path.getFileName());
            } else {
                System.out.println("Loaded " + loadedCount + " character(s)");
            }
        }catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
    }


    private static String serializeCharacter(Character c) {
        String safeName = c.getName().replace("|", " ").trim();

        return c.getClassName() + "|"
                + safeName + "|"
                + c.getAccuracy() + "|"
                + c.getAttack() + "|"
                + c.getPhysicalDefense() + "|"
                + c.getMagicalDefense() + "|"
                + c.getSpeed();
    }

    private static Character createSubclassInstance(String className, String name, Random rng) {
        return switch (className) {
            case "Dream" -> new Dream(name, rng);
            case "Stars" -> new Stars(name, rng);
            case "Infinity" -> new Infinity(name, rng);
            case "Black Moon" -> new BlackMoon(name, rng);
            default -> null;
        };
    }

    private static Path promptSavePath(Scanner scanner){
        return promptTxtPath(scanner, "Enter filename to save to: ");
    }

    private static Path promptLoadPath(Scanner scanner){
        return promptTxtPath(scanner, "Enter filename to load from: ");
    }

    private static Path promptTxtPath(Scanner scanner, String prompt) {
        while (true) {
            System.out.println(prompt);
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) {
                System.out.println("Filename cannot be blank");
                continue;
            }
            String normalized = raw.toLowerCase(Locale.ROOT).endsWith(".txt") ? raw : raw + ".txt";
            try {
                Path path = Paths.get(normalized);
                if (path.getFileName() == null || path.getFileName().toString().equals(".txt")) {
                    System.out.println("Enter a valid filename.");
                    continue;
                }
                return path;
            } catch (InvalidPathException e) {
                System.out.println("Invalid filename characters.");
            }
        }
    }
}