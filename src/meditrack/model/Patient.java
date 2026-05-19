package meditrack.model;

public class Patient {
    private int id;
    private String name, age, gender, phone, disease, address;

    public Patient(int id, String name, String age, String gender, String phone, String disease, String address) {
        this.id = id; this.name = name; this.age = age; this.gender = gender; this.phone = phone; this.disease = disease; this.address = address;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public String getDisease() { return disease; }
    public String getAddress() { return address; }
    public String toCsv() { return id + "," + name + "," + age + "," + gender + "," + phone + "," + disease + "," + address; }
}
