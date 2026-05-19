package meditrack.model;

public class Doctor {
    private int id;
    private String name, specialization, phone, days, timing;
    public Doctor(int id, String name, String specialization, String phone, String days, String timing) {
        this.id = id; this.name = name; this.specialization = specialization; this.phone = phone; this.days = days; this.timing = timing;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
    public String getDays() { return days; }
    public String getTiming() { return timing; }
    public String toCsv() { return id + "," + name + "," + specialization + "," + phone + "," + days + "," + timing; }
}
