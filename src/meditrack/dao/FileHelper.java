package meditrack.dao;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileHelper {
    public static final String DATA_DIR = "data";

    public static void createFile(String fileName) {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            Path path = Paths.get(DATA_DIR, fileName);
            if (!Files.exists(path)) Files.createFile(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> readLines(String fileName) {
        createFile(fileName);
        try {
            return Files.readAllLines(Paths.get(DATA_DIR, fileName));
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void writeLines(String fileName, List<String> lines) {
        createFile(fileName);
        try {
            Files.write(Paths.get(DATA_DIR, fileName), lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void appendLine(String fileName, String line) {
        createFile(fileName);
        try (FileWriter fw = new FileWriter(Paths.get(DATA_DIR, fileName).toFile(), true)) {
            fw.write(line + System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int nextId(String fileName) {
        int max = 0;
        for (String line : readLines(fileName)) {
            String[] parts = line.split(",", -1);
            try { if (parts.length > 0) max = Math.max(max, Integer.parseInt(parts[0])); } catch (Exception ignored) {}
        }
        return max + 1;
    }
}
