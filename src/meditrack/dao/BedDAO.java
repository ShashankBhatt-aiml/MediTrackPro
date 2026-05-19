package meditrack.dao;

import java.util.*;
import meditrack.model.Bed;

public class BedDAO {
    private static final String FILE = "beds.txt";
    public static void add(Bed b) { FileHelper.appendLine(FILE, b.toCsv()); }
    public static int nextId() { return FileHelper.nextId(FILE); }
    public static List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) list.add(line.split(",", -1));
        return list;
    }
    public static void assign(String id, String patientId) { updateBed(id, "Occupied", patientId); }
    public static void discharge(String id) { updateBed(id, "Available", ""); }
    private static void updateBed(String id, String status, String patientId) {
        List<String> out = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) {
            String[] p = line.split(",", -1);
            if (p.length >= 5 && p[0].equals(id)) { p[3] = status; p[4] = patientId; }
            out.add(String.join(",", p));
        }
        FileHelper.writeLines(FILE, out);
    }
}
