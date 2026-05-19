package meditrack.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("MediTrack Pro - Dashboard");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 1, 10, 10));

        JLabel title = new JLabel("MediTrack Pro", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title);
        add(new JLabel("Smart Hospital Appointment & Bed Management System", SwingConstants.CENTER));

        JButton patient = new JButton("Patient Management");
        JButton doctor = new JButton("Doctor Management");
        JButton appointment = new JButton("Appointment Booking");
        JButton bed = new JButton("Bed Management");
        JButton bill = new JButton("Billing System");
        JButton logout = new JButton("Logout");

        add(patient); add(doctor); add(appointment); add(bed); add(bill); add(logout);

        patient.addActionListener(e -> { new PatientFrame().setVisible(true); dispose(); });
        doctor.addActionListener(e -> { new DoctorFrame().setVisible(true); dispose(); });
        appointment.addActionListener(e -> { new AppointmentFrame().setVisible(true); dispose(); });
        bed.addActionListener(e -> { new BedFrame().setVisible(true); dispose(); });
        bill.addActionListener(e -> { new BillingFrame().setVisible(true); dispose(); });
        logout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
    }
}
