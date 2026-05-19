package meditrack.dao;

import java.util.*;
import meditrack.model.Bill;

public class BillDAO {
    private static final String FILE = "bills.txt";
    public static void add(Bill b) { FileHelper.appendLine(FILE, b.toCsv()); }
    public static int nextId() { return FileHelper.nextId(FILE); }
    public static List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        for (String line : FileHelper.readLines(FILE)) list.add(line.split(",", -1));
        return list;
    }
}
