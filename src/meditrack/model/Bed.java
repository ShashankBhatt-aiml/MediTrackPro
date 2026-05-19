package meditrack.model;

public class Bed {
    private int id;
    private String bedNumber, wardType, status, patientId;
    public Bed(int id, String bedNumber, String wardType, String status, String patientId) {
        this.id = id; this.bedNumber = bedNumber; this.wardType = wardType; this.status = status; this.patientId = patientId;
    }
    public int getId() { return id; }
    public String getBedNumber() { return bedNumber; }
    public String getWardType() { return wardType; }
    public String getStatus() { return status; }
    public String getPatientId() { return patientId; }
    public String toCsv() { return id + "," + bedNumber + "," + wardType + "," + status + "," + patientId; }
}
