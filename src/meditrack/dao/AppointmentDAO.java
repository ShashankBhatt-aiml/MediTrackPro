package meditrack.dao;

import java.util.*;
import meditrack.model.Appointment;

public class AppointmentDAO {
    private static final String FILE = "appointments.txt";
    public static void add(Appointment a) { FileHelper.appendLine(FILE, a.toCsv()); }
    public static int nextId() { return FileHelper.nextId(FILE); }
    public static List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) list.add(line.split(",", -1));
        return list;
    }
    public static void cancel(String id) {
        List<String> out = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) {
            String[] p = line.split(",", -1);
            if (p.length >= 6 && p[0].equals(id)) p[5] = "Cancelled";
            out.add(String.join(",", p));
        }
        FileHelper.writeLines(FILE, out);
    }
}
