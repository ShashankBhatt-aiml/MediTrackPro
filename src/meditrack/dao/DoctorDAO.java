package meditrack.dao;

import java.util.*;
import meditrack.model.Doctor;

public class DoctorDAO {
    private static final String FILE = "doctors.txt";
    public static void add(Doctor d) { FileHelper.appendLine(FILE, d.toCsv()); }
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
