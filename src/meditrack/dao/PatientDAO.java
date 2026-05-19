package meditrack.dao;

import java.util.*;
import meditrack.model.Patient;

public class PatientDAO {
    private static final String FILE = "patients.txt";
    public static void add(Patient p) { FileHelper.appendLine(FILE, p.toCsv()); }
    public static int nextId() { return FileHelper.nextId(FILE); }
    public static List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) list.add(line.split(",", -1));
        return list;
    }
    public static void delete(String id) {
        List<String> out = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) if (!line.startsWith(id + ",")) out.add(line);
        FileHelper.writeLines(FILE, out);
    }
}
