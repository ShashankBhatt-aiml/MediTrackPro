package meditrack.model;

public class Bill {
    private int id;
    private String patientId, appointmentFee, bedCharges, medicineCharges, total, date;
    public Bill(int id, String patientId, String appointmentFee, String bedCharges, String medicineCharges, String total, String date) {
        this.id = id; this.patientId = patientId; this.appointmentFee = appointmentFee; this.bedCharges = bedCharges; this.medicineCharges = medicineCharges; this.total = total; this.date = date;
    }
    public int getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getAppointmentFee() { return appointmentFee; }
    public String getBedCharges() { return bedCharges; }
    public String getMedicineCharges() { return medicineCharges; }
    public String getTotal() { return total; }
    public String getDate() { return date; }
    public String toCsv() { return id + "," + patientId + "," + appointmentFee + "," + bedCharges + "," + medicineCharges + "," + total + "," + date; }
}
