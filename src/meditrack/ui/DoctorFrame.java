package meditrack.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import meditrack.dao.DoctorDAO;
import meditrack.model.Doctor;

public class DoctorFrame extends JFrame {
    JTextField id, name, specialization, phone, days, timing;
    DefaultTableModel model;
    public DoctorFrame() {
        setTitle("Doctor Management"); setSize(750, 450); setLocationRelativeTo(null); setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setLayout(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(6,2,5,5));
        id = new JTextField(); id.setEditable(false); name = new JTextField(); specialization = new JTextField(); phone = new JTextField(); days = new JTextField(); timing = new JTextField();
        form.add(new JLabel("ID")); form.add(id); form.add(new JLabel("Name")); form.add(name); form.add(new JLabel("Specialization")); form.add(specialization);
        form.add(new JLabel("Phone")); form.add(phone); form.add(new JLabel("Available Days")); form.add(days); form.add(new JLabel("Timing")); form.add(timing); add(form, BorderLayout.NORTH);
        model = new DefaultTableModel(new String[]{"ID","Name","Specialization","Phone","Days","Timing"},0); JTable table = new JTable(model); add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel buttons = new JPanel(); JButton add = new JButton("Add"); JButton delete = new JButton("Delete Selected"); JButton refresh = new JButton("Refresh"); JButton back = new JButton("Back");
        buttons.add(add); buttons.add(delete); buttons.add(refresh); buttons.add(back); add(buttons, BorderLayout.SOUTH);
        add.addActionListener(e -> addDoctor()); delete.addActionListener(e -> {int r=table.getSelectedRow(); if(r>=0){DoctorDAO.delete(model.getValueAt(r,0).toString()); load();}}); refresh.addActionListener(e -> load()); back.addActionListener(e -> {new DashboardFrame().setVisible(true); dispose();}); load();
    }
    void addDoctor(){ if(name.getText().trim().isEmpty()){JOptionPane.showMessageDialog(this,"Name is required"); return;} DoctorDAO.add(new Doctor(DoctorDAO.nextId(), name.getText(), specialization.getText(), phone.getText(), days.getText(), timing.getText())); clear(); load(); JOptionPane.showMessageDialog(this,"Doctor added");}
    void load(){ model.setRowCount(0); for(String[] r: DoctorDAO.getAll()) if(r.length>=6) model.addRow(r); id.setText(String.valueOf(DoctorDAO.nextId())); }
    void clear(){ name.setText(""); specialization.setText(""); phone.setText(""); days.setText(""); timing.setText(""); }
}
