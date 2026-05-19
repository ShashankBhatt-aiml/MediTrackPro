package meditrack.model;

public class Appointment {
    private int id;
    private String patientId, doctorId, date, time, status;
    public Appointment(int id, String patientId, String doctorId, String date, String time, String status) {
        this.id = id; this.patientId = patientId; this.doctorId = doctorId; this.date = date; this.time = time; this.status = status;
    }
    public int getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
    public String toCsv() { return id + "," + patientId + "," + doctorId + "," + date + "," + time + "," + status; }
}
